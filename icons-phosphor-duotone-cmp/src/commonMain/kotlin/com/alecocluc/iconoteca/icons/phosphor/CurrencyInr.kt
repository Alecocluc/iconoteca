package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CurrencyInr: ImageVector
    get() {
        if (_CurrencyInr != null) {
            return _CurrencyInr!!
        }
        _CurrencyInr = ImageVector.Builder(
            name = "CurrencyInr",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(160f, 92f)
                arcToRelative(52f, 52f, 0f, false, true, -52f, 52f)
                horizontalLineTo(72f)
                verticalLineTo(40f)
                horizontalLineToRelative(36f)
                arcTo(52f, 52f, 0f, false, true, 160f, 92f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 80f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(167.85f)
                curveToRelative(0.09f, 1.32f, 0.15f, 2.65f, 0.15f, 4f)
                arcToRelative(60.07f, 60.07f, 0f, false, true, -60f, 60f)
                horizontalLineTo(92.69f)
                lineToRelative(72.69f, 66.08f)
                arcToRelative(8f, 8f, 0f, true, true, -10.76f, 11.84f)
                lineToRelative(-88f, -80f)
                arcTo(8f, 8f, 0f, false, true, 72f, 136f)
                horizontalLineToRelative(36f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, 44f, -44f)
                curveToRelative(0f, -1.35f, -0.07f, -2.68f, -0.19f, -4f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(75.17f)
                arcTo(44f, 44f, 0f, false, false, 108f, 48f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(148.74f)
                arcToRelative(60.13f, 60.13f, 0f, false, true, 15.82f, 24f)
                horizontalLineTo(200f)
                arcTo(8f, 8f, 0f, false, true, 208f, 80f)
                close()
            }
        }.build()
        return _CurrencyInr!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyInr: ImageVector? = null
