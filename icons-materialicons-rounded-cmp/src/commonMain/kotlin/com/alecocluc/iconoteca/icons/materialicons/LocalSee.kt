package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.LocalSee: ImageVector
    get() {
        if (_LocalSee != null) {
            return _LocalSee!!
        }
        _LocalSee = ImageVector.Builder(
            name = "LocalSee",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 14f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                curveToRelative(1.23f, 0f, 2.25f, -0.9f, 2.46f, -2.07f)
                curveToRelative(-1f, -1.01f, -1.83f, -1.98f, -2.48f, -2.93f)
                arcTo(2.51f, 2.51f, 0f, false, false, 9.5f, 14f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.65f, 17.08f)
                arcToRelative(1f, 1f, 0f, false, true, -1.3f, 0f)
                curveToRelative(-1.26f, -1.08f, -0.7f, -0.61f, -1.3f, -1.14f)
                curveToRelative(-0.83f, 1.74f, -2.73f, 2.87f, -4.85f, 2.5f)
                arcToRelative(4.514f, 4.514f, 0f, false, true, -3.63f, -3.63f)
                arcToRelative(4.488f, 4.488f, 0f, false, true, 3.31f, -5.14f)
                curveTo(10.3f, 8.45f, 10f, 7.28f, 10f, 6.15f)
                curveToRelative(0f, -0.75f, 0.1f, -1.47f, 0.28f, -2.15f)
                horizontalLineToRelative(-0.4f)
                curveToRelative(-0.56f, 0f, -1.1f, 0.24f, -1.48f, 0.65f)
                lineTo(7.17f, 6f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-6.03f)
                curveToRelative(-1.41f, 1.49f, -2.65f, 2.51f, -3.35f, 3.11f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.34f, 14.42f)
                curveToRelative(0.37f, 0.33f, 0.95f, 0.33f, 1.33f, 0f)
                curveTo(22.22f, 11.25f, 24f, 8.5f, 24f, 6.15f)
                curveTo(24f, 2.42f, 21.15f, 0f, 18f, 0f)
                reflectiveCurveToRelative(-6f, 2.42f, -6f, 6.15f)
                curveToRelative(0f, 2.35f, 1.78f, 5.1f, 5.34f, 8.27f)
                close()
                moveToRelative(-0.07f, -9.17f)
                lineTo(18f, 3f)
                lineToRelative(0.73f, 2.25f)
                horizontalLineTo(21f)
                lineToRelative(-1.85f, 1.47f)
                lineToRelative(0.7f, 2.28f)
                lineTo(18f, 7.59f)
                lineTo(16.15f, 9f)
                lineToRelative(0.7f, -2.28f)
                lineTo(15f, 5.25f)
                horizontalLineToRelative(2.27f)
                close()
            }
        }.build()
        return _LocalSee!!
    }

@Suppress("ObjectPropertyName")
private var _LocalSee: ImageVector? = null
