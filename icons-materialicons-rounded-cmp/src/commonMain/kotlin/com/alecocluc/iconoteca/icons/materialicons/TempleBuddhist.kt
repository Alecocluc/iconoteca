package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.TempleBuddhist: ImageVector
    get() {
        if (_TempleBuddhist != null) {
            return _TempleBuddhist!!
        }
        _TempleBuddhist = ImageVector.Builder(
            name = "TempleBuddhist",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.85f, 9.01f)
                curveToRelative(-0.41f, 0f, -0.82f, 0.24f, -0.95f, 0.63f)
                curveToRelative(-0.26f, 0.79f, -1.01f, 1.36f, -1.88f, 1.36f)
                horizontalLineTo(4.98f)
                curveToRelative(-0.87f, 0f, -1.62f, -0.57f, -1.88f, -1.36f)
                curveToRelative(-0.13f, -0.39f, -0.53f, -0.62f, -0.94f, -0.62f)
                curveToRelative(-0.66f, 0f, -1.16f, 0.64f, -0.95f, 1.26f)
                arcTo(4f, 4f, 0f, false, false, 4f, 12.86f)
                verticalLineTo(20f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-2.89f)
                curveToRelative(0f, -1f, 0.68f, -1.92f, 1.66f, -2.08f)
                arcTo(2f, 2f, 0f, false, true, 14f, 19f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(4f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-7.14f)
                curveToRelative(0.46f, -0.12f, 2.22f, -0.76f, 2.81f, -2.58f)
                curveToRelative(0.2f, -0.63f, -0.3f, -1.28f, -0.96f, -1.27f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 8.86f)
                verticalLineTo(10f)
                horizontalLineToRelative(12f)
                verticalLineTo(8.86f)
                curveToRelative(0.46f, -0.12f, 2.22f, -0.76f, 2.81f, -2.58f)
                curveToRelative(0.2f, -0.63f, -0.3f, -1.27f, -0.96f, -1.27f)
                curveToRelative(-0.41f, 0f, -0.82f, 0.24f, -0.95f, 0.63f)
                curveToRelative(-0.26f, 0.79f, -1.01f, 1.36f, -1.88f, 1.36f)
                horizontalLineTo(6.98f)
                curveToRelative(-0.87f, 0f, -1.62f, -0.57f, -1.88f, -1.36f)
                curveToRelative(-0.13f, -0.39f, -0.53f, -0.62f, -0.94f, -0.62f)
                curveToRelative(-0.66f, 0f, -1.16f, 0.64f, -0.95f, 1.26f)
                arcTo(3.98f, 3.98f, 0f, false, false, 6f, 8.86f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.2f, 2.07f)
                lineTo(8.25f, 6f)
                horizontalLineToRelative(7.5f)
                lineTo(12.8f, 2.07f)
                arcToRelative(0.993f, 0.993f, 0f, false, false, -1.6f, 0f)
                close()
            }
        }.build()
        return _TempleBuddhist!!
    }

@Suppress("ObjectPropertyName")
private var _TempleBuddhist: ImageVector? = null
