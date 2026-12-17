package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AssuredWorkload: ImageVector
    get() {
        if (_AssuredWorkload != null) {
            return _AssuredWorkload!!
        }
        _AssuredWorkload = ImageVector.Builder(
            name = "AssuredWorkload",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(6.47f, 6f)
                horizontalLineToRelative(11.06f)
                lineTo(12f, 3.24f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 10f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(7f)
                horizontalLineTo(5f)
                close()
                moveToRelative(6f, 0f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(11f, -4f)
                lineTo(12f, 1f)
                lineTo(2f, 6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(20f)
                verticalLineTo(6f)
                close()
                moveTo(6.47f, 6f)
                lineTo(12f, 3.24f)
                lineTo(17.53f, 6f)
                horizontalLineTo(6.47f)
                close()
                moveTo(2f, 19f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(12.4f)
                curveToRelative(-0.21f, -0.64f, -0.32f, -1.31f, -0.36f, -2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(17f, -6.74f)
                verticalLineTo(10f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3.26f)
                close()
                moveTo(20f, 14f)
                lineToRelative(-4f, 2f)
                verticalLineToRelative(2.55f)
                curveToRelative(0f, 2.52f, 1.71f, 4.88f, 4f, 5.45f)
                curveToRelative(2.29f, -0.57f, 4f, -2.93f, 4f, -5.45f)
                verticalLineTo(16f)
                lineToRelative(-4f, -2f)
                close()
                moveToRelative(-0.72f, 7f)
                lineToRelative(-2.03f, -2.03f)
                lineToRelative(1.06f, -1.06f)
                lineToRelative(0.97f, 0.97f)
                lineToRelative(2.41f, -2.38f)
                lineToRelative(1.06f, 1.06f)
                lineTo(19.28f, 21f)
                close()
            }
        }.build()
        return _AssuredWorkload!!
    }

@Suppress("ObjectPropertyName")
private var _AssuredWorkload: ImageVector? = null
