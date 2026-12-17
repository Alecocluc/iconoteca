package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Face2: ImageVector
    get() {
        if (_Face2 != null) {
            return _Face2!!
        }
        _Face2 = ImageVector.Builder(
            name = "Face2",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.97f, 13.52f)
                verticalLineToRelative(-0.04f)
                curveTo(23.21f, 12.38f, 24f, 10.78f, 24f, 9f)
                curveToRelative(0f, -3.31f, -2.69f, -6f, -6f, -6f)
                curveToRelative(-0.26f, 0f, -0.52f, 0.02f, -0.78f, 0.06f)
                arcToRelative(5.98f, 5.98f, 0f, false, false, -10.44f, 0f)
                curveTo(6.52f, 3.02f, 6.26f, 3f, 6f, 3f)
                curveTo(2.69f, 3f, 0f, 5.69f, 0f, 9f)
                curveToRelative(0f, 1.78f, 0.79f, 3.38f, 2.02f, 4.48f)
                verticalLineToRelative(0.04f)
                arcTo(6.008f, 6.008f, 0f, false, false, 0f, 18f)
                curveToRelative(0f, 3.31f, 2.69f, 6f, 6f, 6f)
                curveToRelative(1.39f, 0f, 2.67f, -0.48f, 3.69f, -1.28f)
                curveToRelative(0.74f, 0.18f, 1.51f, 0.28f, 2.31f, 0.28f)
                reflectiveCurveToRelative(1.57f, -0.1f, 2.31f, -0.28f)
                curveToRelative(1.02f, 0.8f, 2.3f, 1.28f, 3.69f, 1.28f)
                curveToRelative(3.31f, 0f, 6f, -2.69f, 6f, -6f)
                curveToRelative(0f, -1.78f, -0.79f, -3.38f, -2.03f, -4.48f)
                close()
                moveTo(12f, 21f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                curveToRelative(0f, -3.72f, 2.56f, -6.85f, 6f, -7.74f)
                verticalLineToRelative(0.05f)
                curveToRelative(0f, 3.34f, 2.72f, 6.06f, 6.06f, 6.06f)
                curveToRelative(1.26f, 0f, 2.45f, -0.39f, 3.45f, -1.09f)
                curveToRelative(0.31f, 0.86f, 0.49f, 1.77f, 0.49f, 2.72f)
                curveToRelative(0f, 4.41f, -3.59f, 8f, -8f, 8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.75f, 14f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.75f, 14f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                close()
            }
        }.build()
        return _Face2!!
    }

@Suppress("ObjectPropertyName")
private var _Face2: ImageVector? = null
