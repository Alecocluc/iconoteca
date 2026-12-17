package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MoveUp: ImageVector
    get() {
        if (_MoveUp != null) {
            return _MoveUp!!
        }
        _MoveUp = ImageVector.Builder(
            name = "MoveUp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.01f, 13.28f)
                arcTo(4.985f, 4.985f, 0f, false, true, 7.08f, 8.1f)
                lineToRelative(-0.79f, 0.78f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineToRelative(2.59f, -2.59f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineTo(7.71f, 3.7f)
                arcTo(0.996f, 0.996f, 0f, true, false, 6.3f, 5.11f)
                lineToRelative(0.88f, 0.88f)
                verticalLineToRelative(0.06f)
                arcToRelative(6.995f, 6.995f, 0f, false, false, -6.15f, 7.47f)
                curveTo(1.29f, 17.22f, 4.55f, 20f, 8.26f, 20f)
                horizontalLineTo(10f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineTo(8.22f)
                curveToRelative(-2.7f, 0f, -5.07f, -2.04f, -5.21f, -4.72f)
                close()
                moveTo(13f, 15f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                close()
                moveToRelative(7f, 3f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(0f, -14f)
                horizontalLineToRelative(-5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
            }
        }.build()
        return _MoveUp!!
    }

@Suppress("ObjectPropertyName")
private var _MoveUp: ImageVector? = null
