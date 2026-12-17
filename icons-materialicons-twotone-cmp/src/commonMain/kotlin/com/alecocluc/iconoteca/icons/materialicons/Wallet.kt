package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Wallet: ImageVector
    get() {
        if (_Wallet != null) {
            return _Wallet!!
        }
        _Wallet = ImageVector.Builder(
            name = "Wallet",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(18f, 10f)
                horizontalLineTo(6f)
                curveToRelative(-0.84f, 0f, -1.55f, 0.52f, -1.85f, 1.25f)
                lineToRelative(11.11f, 2.72f)
                curveToRelative(0.31f, 0.08f, 0.64f, 0f, 0.88f, -0.2f)
                lineToRelative(3.49f, -2.92f)
                curveToRelative(-0.37f, -0.51f, -0.96f, -0.85f, -1.63f, -0.85f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineTo(6f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(0.55f)
                curveTo(4.59f, 8.21f, 5.27f, 8f, 6f, 8f)
                horizontalLineToRelative(12f)
                curveToRelative(0.73f, 0f, 1.41f, 0.21f, 2f, 0.55f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 4f)
                horizontalLineTo(6f)
                curveTo(3.79f, 4f, 2f, 5.79f, 2f, 8f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 2.21f, 1.79f, 4f, 4f, 4f)
                horizontalLineToRelative(12f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                verticalLineTo(8f)
                curveToRelative(0f, -2.21f, -1.79f, -4f, -4f, -4f)
                close()
                moveToRelative(-1.86f, 9.77f)
                curveToRelative(-0.24f, 0.2f, -0.57f, 0.28f, -0.88f, 0.2f)
                lineTo(4.15f, 11.25f)
                curveTo(4.45f, 10.52f, 5.16f, 10f, 6f, 10f)
                horizontalLineToRelative(12f)
                curveToRelative(0.67f, 0f, 1.26f, 0.34f, 1.63f, 0.84f)
                lineToRelative(-3.49f, 2.93f)
                close()
                moveTo(20f, 8.55f)
                curveToRelative(-0.59f, -0.34f, -1.27f, -0.55f, -2f, -0.55f)
                horizontalLineTo(6f)
                curveToRelative(-0.73f, 0f, -1.41f, 0.21f, -2f, 0.55f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(12f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(0.55f)
                close()
            }
        }.build()
        return _Wallet!!
    }

@Suppress("ObjectPropertyName")
private var _Wallet: ImageVector? = null
