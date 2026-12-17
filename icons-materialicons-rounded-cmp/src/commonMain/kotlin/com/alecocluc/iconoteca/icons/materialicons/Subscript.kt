package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Subscript: ImageVector
    get() {
        if (_Subscript != null) {
            return _Subscript!!
        }
        _Subscript = ImageVector.Builder(
            name = "Subscript",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.52f, 10.73f)
                lineTo(7.3f, 5.72f)
                arcToRelative(1.112f, 1.112f, 0f, true, true, 1.88f, -1.19f)
                lineToRelative(2.76f, 4.46f)
                horizontalLineToRelative(0.12f)
                lineToRelative(2.74f, -4.45f)
                curveToRelative(0.21f, -0.34f, 0.57f, -0.54f, 0.96f, -0.54f)
                curveToRelative(0.88f, 0f, 1.42f, 0.98f, 0.94f, 1.72f)
                lineToRelative(-3.23f, 5f)
                lineToRelative(3.55f, 5.55f)
                curveToRelative(0.48f, 0.75f, -0.06f, 1.73f, -0.94f, 1.73f)
                curveToRelative(-0.38f, 0f, -0.74f, -0.2f, -0.95f, -0.52f)
                lineToRelative(-3.07f, -4.89f)
                horizontalLineToRelative(-0.12f)
                lineToRelative(-3.07f, 4.89f)
                curveToRelative(-0.2f, 0.32f, -0.56f, 0.52f, -0.95f, 0.52f)
                curveToRelative(-0.88f, 0f, -1.42f, -0.97f, -0.94f, -1.72f)
                lineToRelative(3.54f, -5.55f)
                close()
                moveTo(23f, 19.5f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                horizontalLineTo(20f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1f)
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
        return _Subscript!!
    }

@Suppress("ObjectPropertyName")
private var _Subscript: ImageVector? = null
