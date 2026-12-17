package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Psychology: ImageVector
    get() {
        if (_Psychology != null) {
            return _Psychology!!
        }
        _Psychology = ImageVector.Builder(
            name = "Psychology",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 8.57f)
                arcToRelative(1.43f, 1.43f, 0f, true, false, 0f, 2.86f)
                arcToRelative(1.43f, 1.43f, 0f, false, false, 0f, -2.86f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.21f, 3f)
                curveToRelative(-3.84f, -0.11f, -7f, 2.87f, -7.19f, 6.64f)
                lineTo(4.1f, 12.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, 0.8f)
                horizontalLineTo(6f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(5f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-3.68f)
                arcToRelative(7.004f, 7.004f, 0f, false, false, 4f, -6.58f)
                curveToRelative(-0.14f, -3.62f, -3.18f, -6.63f, -6.79f, -6.74f)
                close()
                moveTo(16f, 10f)
                curveToRelative(0f, 0.13f, -0.01f, 0.26f, -0.02f, 0.39f)
                lineToRelative(0.83f, 0.66f)
                curveToRelative(0.08f, 0.06f, 0.1f, 0.16f, 0.05f, 0.25f)
                lineToRelative(-0.8f, 1.39f)
                curveToRelative(-0.05f, 0.09f, -0.16f, 0.12f, -0.24f, 0.09f)
                lineToRelative(-0.99f, -0.4f)
                curveToRelative(-0.21f, 0.16f, -0.43f, 0.29f, -0.67f, 0.39f)
                lineTo(14f, 13.83f)
                curveToRelative(-0.01f, 0.1f, -0.1f, 0.17f, -0.2f, 0.17f)
                horizontalLineToRelative(-1.6f)
                curveToRelative(-0.1f, 0f, -0.18f, -0.07f, -0.2f, -0.17f)
                lineToRelative(-0.15f, -1.06f)
                curveToRelative(-0.25f, -0.1f, -0.47f, -0.23f, -0.68f, -0.39f)
                lineToRelative(-0.99f, 0.4f)
                curveToRelative(-0.09f, 0.03f, -0.2f, 0f, -0.25f, -0.09f)
                lineToRelative(-0.8f, -1.39f)
                arcToRelative(0.19f, 0.19f, 0f, false, true, 0.05f, -0.25f)
                lineToRelative(0.84f, -0.66f)
                curveToRelative(-0.01f, -0.13f, -0.02f, -0.26f, -0.02f, -0.39f)
                reflectiveCurveToRelative(0.02f, -0.27f, 0.04f, -0.39f)
                lineToRelative(-0.85f, -0.66f)
                curveToRelative(-0.08f, -0.06f, -0.1f, -0.16f, -0.05f, -0.26f)
                lineToRelative(0.8f, -1.38f)
                curveToRelative(0.05f, -0.09f, 0.15f, -0.12f, 0.24f, -0.09f)
                lineToRelative(1f, 0.4f)
                curveToRelative(0.2f, -0.15f, 0.43f, -0.29f, 0.67f, -0.39f)
                lineTo(12f, 6.17f)
                curveToRelative(0.02f, -0.1f, 0.1f, -0.17f, 0.2f, -0.17f)
                horizontalLineToRelative(1.6f)
                curveToRelative(0.1f, 0f, 0.18f, 0.07f, 0.2f, 0.17f)
                lineToRelative(0.15f, 1.06f)
                curveToRelative(0.24f, 0.1f, 0.46f, 0.23f, 0.67f, 0.39f)
                lineToRelative(1f, -0.4f)
                curveToRelative(0.09f, -0.03f, 0.2f, 0f, 0.24f, 0.09f)
                lineToRelative(0.8f, 1.38f)
                arcToRelative(0.2f, 0.2f, 0f, false, true, -0.05f, 0.26f)
                lineToRelative(-0.85f, 0.66f)
                curveToRelative(0.03f, 0.12f, 0.04f, 0.25f, 0.04f, 0.39f)
                close()
            }
        }.build()
        return _Psychology!!
    }

@Suppress("ObjectPropertyName")
private var _Psychology: ImageVector? = null
