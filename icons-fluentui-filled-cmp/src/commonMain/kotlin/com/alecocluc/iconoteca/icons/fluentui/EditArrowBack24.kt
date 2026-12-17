package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EditArrowBack24: ImageVector
    get() {
        if (_EditArrowBack24 != null) {
            return _EditArrowBack24!!
        }
        _EditArrowBack24 = ImageVector.Builder(
            name = "EditArrowBack24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 23f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, 11f)
                close()
                moveToRelative(-1.15f, -8.35f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-0.64f, 0.65f)
                horizontalLineToRelative(2.04f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-2.04f)
                lineToRelative(0.64f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(1.5f, -1.5f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveToRelative(0.54f, -11.6f)
                arcToRelative(3.58f, 3.58f, 0f, true, true, 5.06f, 5.06f)
                lineToRelative(-0.89f, 0.89f)
                lineTo(15f, 3.94f)
                lineToRelative(0.9f, -0.9f)
                close()
                moveTo(13.94f, 5f)
                lineToRelative(-10f, 10f)
                curveToRelative(-0.4f, 0.4f, -0.7f, 0.92f, -0.82f, 1.48f)
                lineToRelative(-1.1f, 4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.9f, 0.9f)
                lineToRelative(4.6f, -1.1f)
                arcTo(3.1f, 3.1f, 0f, false, false, 9f, 20.06f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(6.52f, 6.52f, 0f, false, true, 7.76f, -7.76f)
                lineTo(19f, 10.06f)
                lineTo(13.94f, 5f)
                close()
            }
        }.build()
        return _EditArrowBack24!!
    }

@Suppress("ObjectPropertyName")
private var _EditArrowBack24: ImageVector? = null
