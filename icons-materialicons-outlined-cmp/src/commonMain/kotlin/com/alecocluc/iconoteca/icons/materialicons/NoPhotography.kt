package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.NoPhotography: ImageVector
    get() {
        if (_NoPhotography != null) {
            return _NoPhotography!!
        }
        _NoPhotography = ImageVector.Builder(
            name = "NoPhotography",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.9f, 6.07f)
                lineTo(7.48f, 4.66f)
                lineTo(9f, 3f)
                horizontalLineToRelative(6f)
                lineToRelative(1.83f, 2f)
                horizontalLineTo(20f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 0.05f, -0.01f, 0.1f, -0.02f, 0.16f)
                lineTo(20f, 17.17f)
                verticalLineTo(7f)
                horizontalLineToRelative(-4.05f)
                lineToRelative(-1.83f, -2f)
                horizontalLineTo(9.88f)
                lineTo(8.9f, 6.07f)
                close()
                moveToRelative(11.59f, 17.24f)
                lineTo(18.17f, 21f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.59f, 0.27f, -1.12f, 0.68f, -1.49f)
                lineToRelative(-2f, -2f)
                lineTo(2.1f, 2.1f)
                lineToRelative(19.8f, 19.8f)
                lineToRelative(-1.41f, 1.41f)
                close()
                moveTo(9.19f, 12.02f)
                curveToRelative(-0.11f, 0.31f, -0.19f, 0.63f, -0.19f, 0.98f)
                curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
                curveToRelative(0.35f, 0f, 0.67f, -0.08f, 0.98f, -0.19f)
                lineToRelative(-3.79f, -3.79f)
                close()
                moveTo(16.17f, 19f)
                lineToRelative(-1.68f, -1.68f)
                curveToRelative(-0.73f, 0.43f, -1.58f, 0.68f, -2.49f, 0.68f)
                curveToRelative(-2.76f, 0f, -5f, -2.24f, -5f, -5f)
                curveToRelative(0f, -0.91f, 0.25f, -1.76f, 0.68f, -2.49f)
                lineTo(4.17f, 7f)
                horizontalLineTo(4f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(12.17f)
                close()
                moveToRelative(-1.36f, -7.02f)
                lineToRelative(2.07f, 2.07f)
                curveToRelative(0.08f, -0.34f, 0.12f, -0.69f, 0.12f, -1.05f)
                curveToRelative(0f, -2.76f, -2.24f, -5f, -5f, -5f)
                curveToRelative(-0.36f, 0f, -0.71f, 0.04f, -1.06f, 0.12f)
                lineToRelative(2.07f, 2.07f)
                curveToRelative(0.84f, 0.3f, 1.5f, 0.96f, 1.8f, 1.79f)
                close()
            }
        }.build()
        return _NoPhotography!!
    }

@Suppress("ObjectPropertyName")
private var _NoPhotography: ImageVector? = null
