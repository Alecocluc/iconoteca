package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded._1xMobiledata: ImageVector
    get() {
        if (__1xMobiledata != null) {
            return __1xMobiledata!!
        }
        __1xMobiledata = ImageVector.Builder(
            name = "_1xMobiledata",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 7f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineTo(9f)
                horizontalLineTo(5f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
                moveToRelative(10.83f, 4.72f)
                lineToRelative(1.92f, -3.21f)
                arcTo(0.997f, 0.997f, 0f, false, false, 16.9f, 7f)
                arcToRelative(0.99f, 0.99f, 0f, false, false, -0.86f, 0.49f)
                lineToRelative(-1.37f, 2.28f)
                lineToRelative(-1.38f, -2.29f)
                curveToRelative(-0.18f, -0.3f, -0.5f, -0.48f, -0.85f, -0.48f)
                curveToRelative(-0.78f, 0f, -1.26f, 0.85f, -0.86f, 1.51f)
                lineToRelative(1.92f, 3.21f)
                lineToRelative(-2.26f, 3.77f)
                curveToRelative(-0.4f, 0.67f, 0.08f, 1.51f, 0.86f, 1.51f)
                curveToRelative(0.35f, 0f, 0.68f, -0.18f, 0.86f, -0.49f)
                lineToRelative(1.71f, -2.85f)
                lineToRelative(1.71f, 2.85f)
                curveToRelative(0.18f, 0.3f, 0.51f, 0.49f, 0.86f, 0.49f)
                horizontalLineToRelative(0.01f)
                curveToRelative(0.78f, 0f, 1.26f, -0.85f, 0.86f, -1.51f)
                lineToRelative(-2.28f, -3.77f)
                close()
            }
        }.build()
        return __1xMobiledata!!
    }

@Suppress("ObjectPropertyName")
private var __1xMobiledata: ImageVector? = null
