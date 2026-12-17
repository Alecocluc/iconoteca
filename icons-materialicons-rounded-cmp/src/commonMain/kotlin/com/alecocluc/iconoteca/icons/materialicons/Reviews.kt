package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Reviews: ImageVector
    get() {
        if (_Reviews != null) {
            return _Reviews!!
        }
        _Reviews = ImageVector.Builder(
            name = "Reviews",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(15.59f)
                curveToRelative(0f, 0.89f, 1.08f, 1.34f, 1.71f, 0.71f)
                lineTo(6f, 18f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-6.43f, 9.57f)
                lineToRelative(-1.12f, 2.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.91f, 0f)
                lineToRelative(-1.12f, -2.44f)
                lineToRelative(-2.44f, -1.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.91f)
                lineToRelative(2.44f, -1.12f)
                lineToRelative(1.12f, -2.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.91f, 0f)
                lineToRelative(1.12f, 2.44f)
                lineToRelative(2.44f, 1.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.91f)
                lineToRelative(-2.44f, 1.12f)
                close()
            }
        }.build()
        return _Reviews!!
    }

@Suppress("ObjectPropertyName")
private var _Reviews: ImageVector? = null
