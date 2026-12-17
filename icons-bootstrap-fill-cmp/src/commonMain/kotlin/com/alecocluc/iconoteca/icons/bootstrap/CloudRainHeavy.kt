package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Fill.CloudRainHeavy: ImageVector
    get() {
        if (_CloudRainHeavy != null) {
            return _CloudRainHeavy!!
        }
        _CloudRainHeavy = ImageVector.Builder(
            name = "CloudRainHeavy",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.176f, 11.032f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.292f, 0.643f)
                lineToRelative(-1.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.936f, -0.35f)
                lineToRelative(1.5f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.644f, -0.293f)
                moveToRelative(3f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.292f, 0.643f)
                lineToRelative(-1.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.936f, -0.35f)
                lineToRelative(1.5f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.644f, -0.293f)
                moveToRelative(3f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.292f, 0.643f)
                lineToRelative(-1.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.936f, -0.35f)
                lineToRelative(1.5f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.644f, -0.293f)
                moveToRelative(3f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.292f, 0.643f)
                lineToRelative(-1.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.936f, -0.35f)
                lineToRelative(1.5f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.644f, -0.293f)
                moveToRelative(0.229f, -7.005f)
                arcToRelative(5.001f, 5.001f, 0f, false, false, -9.499f, -1.004f)
                arcTo(3.5f, 3.5f, 0f, true, false, 3.5f, 10f)
                horizontalLineTo(13f)
                arcToRelative(3f, 3f, 0f, false, false, 0.405f, -5.973f)
            }
        }.build()
        return _CloudRainHeavy!!
    }

@Suppress("ObjectPropertyName")
private var _CloudRainHeavy: ImageVector? = null
