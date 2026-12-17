package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Stroller: ImageVector
    get() {
        if (_Stroller != null) {
            return _Stroller!!
        }
        _Stroller = ImageVector.Builder(
            name = "Stroller",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 20f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 20f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 7f)
                verticalLineToRelative(-0.52f)
                curveTo(22f, 4.56f, 20.52f, 3f, 18.65f, 3f)
                curveToRelative(-1.66f, 0f, -2.54f, 1.27f, -3.18f, 2.03f)
                lineToRelative(-8.8f, 10.32f)
                curveTo(6.12f, 16f, 6.58f, 17f, 7.43f, 17f)
                horizontalLineTo(15f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6.27f)
                curveToRelative(0.58f, -0.68f, 0.97f, -1.27f, 1.65f, -1.27f)
                curveToRelative(0.77f, 0f, 1.35f, 0.66f, 1.35f, 1.48f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(-7.7f, -2.9f)
                arcToRelative(8.962f, 8.962f, 0f, false, false, -9.58f, 0.62f)
                lineToRelative(4.89f, 4.89f)
                lineTo(14.3f, 4.1f)
                close()
            }
        }.build()
        return _Stroller!!
    }

@Suppress("ObjectPropertyName")
private var _Stroller: ImageVector? = null
