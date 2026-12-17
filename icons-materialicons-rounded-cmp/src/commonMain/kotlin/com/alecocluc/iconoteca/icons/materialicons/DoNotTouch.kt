package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.DoNotTouch: ImageVector
    get() {
        if (_DoNotTouch != null) {
            return _DoNotTouch!!
        }
        _DoNotTouch = ImageVector.Builder(
            name = "DoNotTouch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13f, 10.17f)
                lineToRelative(-2.5f, -2.5f)
                verticalLineTo(2.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                verticalLineToRelative(7.92f)
                close()
                moveToRelative(7f, -4.85f)
                curveToRelative(0f, -0.65f, -0.47f, -1.25f, -1.12f, -1.32f)
                curveToRelative(-0.75f, -0.08f, -1.38f, 0.51f, -1.38f, 1.24f)
                verticalLineToRelative(5.25f)
                curveToRelative(0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f)
                reflectiveCurveToRelative(-0.5f, -0.22f, -0.5f, -0.5f)
                verticalLineTo(3.31f)
                curveToRelative(0f, -0.65f, -0.47f, -1.25f, -1.12f, -1.32f)
                curveToRelative(-0.75f, -0.06f, -1.38f, 0.53f, -1.38f, 1.26f)
                verticalLineToRelative(7.92f)
                lineToRelative(6f, 6f)
                verticalLineTo(5.32f)
                close()
                moveTo(9.5f, 4.25f)
                curveTo(9.5f, 3.56f, 8.94f, 3f, 8.25f, 3f)
                curveToRelative(-0.67f, 0f, -1.2f, 0.53f, -1.24f, 1.18f)
                lineTo(9.5f, 6.67f)
                verticalLineTo(4.25f)
                close()
                moveTo(17f, 22f)
                curveToRelative(0.62f, 0f, 1.18f, -0.19f, 1.65f, -0.52f)
                lineToRelative(-0.02f, -0.02f)
                lineToRelative(0.44f, 0.44f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(3.51f, 3.51f)
                arcTo(0.996f, 0.996f, 0f, true, false, 2.1f, 4.92f)
                lineToRelative(4.92f, 4.92f)
                lineTo(7f, 9.83f)
                verticalLineToRelative(4.3f)
                lineToRelative(-2.6f, -1.48f)
                curveToRelative(-0.17f, -0.09f, -0.34f, -0.14f, -0.54f, -0.14f)
                curveToRelative(-0.26f, 0f, -0.5f, 0.09f, -0.7f, 0.26f)
                lineTo(2f, 13.88f)
                lineToRelative(6.8f, 7.18f)
                curveToRelative(0.57f, 0.6f, 1.35f, 0.94f, 2.18f, 0.94f)
                horizontalLineTo(17f)
                close()
            }
        }.build()
        return _DoNotTouch!!
    }

@Suppress("ObjectPropertyName")
private var _DoNotTouch: ImageVector? = null
