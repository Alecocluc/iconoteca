package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Superscript: ImageVector
    get() {
        if (_Superscript != null) {
            return _Superscript!!
        }
        _Superscript = ImageVector.Builder(
            name = "Superscript",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.51f, 12.73f)
                lineTo(7.3f, 7.72f)
                arcToRelative(1.112f, 1.112f, 0f, true, true, 1.88f, -1.19f)
                lineToRelative(2.76f, 4.46f)
                horizontalLineToRelative(0.12f)
                lineToRelative(2.74f, -4.45f)
                curveToRelative(0.2f, -0.34f, 0.56f, -0.54f, 0.95f, -0.54f)
                curveToRelative(0.88f, 0f, 1.42f, 0.98f, 0.94f, 1.72f)
                lineToRelative(-3.23f, 5f)
                lineToRelative(3.55f, 5.55f)
                curveToRelative(0.49f, 0.75f, -0.05f, 1.73f, -0.93f, 1.73f)
                curveToRelative(-0.38f, 0f, -0.74f, -0.2f, -0.95f, -0.52f)
                lineToRelative(-3.07f, -4.89f)
                horizontalLineToRelative(-0.12f)
                lineToRelative(-3.07f, 4.89f)
                curveToRelative(-0.21f, 0.32f, -0.56f, 0.52f, -0.95f, 0.52f)
                curveToRelative(-0.88f, 0f, -1.42f, -0.97f, -0.94f, -1.72f)
                lineToRelative(3.53f, -5.55f)
                close()
                moveTo(23f, 8.5f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                horizontalLineTo(20f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-2.5f)
                curveToRelative(-0.28f, 0f, -0.5f, 0.22f, -0.5f, 0.5f)
                reflectiveCurveToRelative(0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(22f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.28f, 0f, 0.5f, -0.22f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _Superscript!!
    }

@Suppress("ObjectPropertyName")
private var _Superscript: ImageVector? = null
