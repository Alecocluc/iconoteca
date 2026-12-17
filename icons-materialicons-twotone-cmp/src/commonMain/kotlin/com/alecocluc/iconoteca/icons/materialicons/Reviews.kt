package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Reviews: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 17.17f)
                lineTo(5.17f, 16f)
                horizontalLineTo(20f)
                verticalLineTo(4f)
                horizontalLineTo(4f)
                verticalLineToRelative(13.17f)
                close()
                moveToRelative(6.43f, -8.74f)
                lineTo(12f, 5f)
                lineToRelative(1.57f, 3.43f)
                lineTo(17f, 10f)
                lineToRelative(-3.43f, 1.57f)
                lineTo(12f, 15f)
                lineToRelative(-1.57f, -3.43f)
                lineTo(7f, 10f)
                lineToRelative(3.43f, -1.57f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(18f)
                lineToRelative(4f, -4f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 14f)
                horizontalLineTo(5.17f)
                lineTo(4f, 17.17f)
                verticalLineTo(4f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 15f)
                lineToRelative(1.57f, -3.43f)
                lineTo(17f, 10f)
                lineToRelative(-3.43f, -1.57f)
                lineTo(12f, 5f)
                lineToRelative(-1.57f, 3.43f)
                lineTo(7f, 10f)
                lineToRelative(3.43f, 1.57f)
                close()
            }
        }.build()
        return _Reviews!!
    }

@Suppress("ObjectPropertyName")
private var _Reviews: ImageVector? = null
