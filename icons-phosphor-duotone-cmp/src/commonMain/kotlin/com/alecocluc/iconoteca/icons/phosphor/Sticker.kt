package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Sticker: ImageVector
    get() {
        if (_Sticker != null) {
            return _Sticker!!
        }
        _Sticker = ImageVector.Builder(
            name = "Sticker",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 136f)
                curveToRelative(-8f, 24f, -56f, 72f, -80f, 80f)
                verticalLineTo(184f)
                arcToRelative(48f, 48f, 0f, false, true, 48f, -48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 32f)
                horizontalLineTo(88f)
                arcTo(56.06f, 56.06f, 0f, false, false, 32f, 88f)
                verticalLineToRelative(80f)
                arcToRelative(56.06f, 56.06f, 0f, false, false, 56f, 56f)
                horizontalLineToRelative(48f)
                arcToRelative(8.07f, 8.07f, 0f, false, false, 2.53f, -0.41f)
                curveToRelative(26.23f, -8.75f, 76.31f, -58.83f, 85.06f, -85.06f)
                arcTo(8.07f, 8.07f, 0f, false, false, 224f, 136f)
                verticalLineTo(88f)
                arcTo(56.06f, 56.06f, 0f, false, false, 168f, 32f)
                close()
                moveTo(48f, 168f)
                verticalLineTo(88f)
                arcTo(40f, 40f, 0f, false, true, 88f, 48f)
                horizontalLineToRelative(80f)
                arcToRelative(40f, 40f, 0f, false, true, 40f, 40f)
                verticalLineToRelative(40f)
                horizontalLineTo(184f)
                arcToRelative(56.06f, 56.06f, 0f, false, false, -56f, 56f)
                verticalLineToRelative(24f)
                horizontalLineTo(88f)
                arcTo(40f, 40f, 0f, false, true, 48f, 168f)
                close()
                moveToRelative(96f, 35.14f)
                verticalLineTo(184f)
                arcToRelative(40f, 40f, 0f, false, true, 40f, -40f)
                horizontalLineToRelative(19.14f)
                curveTo(191f, 163.5f, 163.5f, 191f, 144f, 203.14f)
                close()
            }
        }.build()
        return _Sticker!!
    }

@Suppress("ObjectPropertyName")
private var _Sticker: ImageVector? = null
