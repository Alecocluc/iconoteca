package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CurrencyDollar: ImageVector
    get() {
        if (_CurrencyDollar != null) {
            return _CurrencyDollar!!
        }
        _CurrencyDollar = ImageVector.Builder(
            name = "CurrencyDollar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 168f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, 40f)
                horizontalLineTo(128f)
                verticalLineTo(128f)
                horizontalLineToRelative(24f)
                arcTo(40f, 40f, 0f, false, true, 192f, 168f)
                close()
                moveTo(112f, 48f)
                arcToRelative(40f, 40f, 0f, false, false, 0f, 80f)
                horizontalLineToRelative(16f)
                verticalLineTo(48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 120f)
                horizontalLineTo(136f)
                verticalLineTo(56f)
                horizontalLineToRelative(8f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcToRelative(48.05f, 48.05f, 0f, false, false, -48f, -48f)
                horizontalLineToRelative(-8f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(40f)
                horizontalLineToRelative(-8f)
                arcToRelative(48f, 48f, 0f, false, false, 0f, 96f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(64f)
                horizontalLineTo(104f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                arcToRelative(48.05f, 48.05f, 0f, false, false, 48f, 48f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(216f)
                horizontalLineToRelative(16f)
                arcToRelative(48f, 48f, 0f, false, false, 0f, -96f)
                close()
                moveToRelative(-40f, 0f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, -64f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(64f)
                close()
                moveToRelative(40f, 80f)
                horizontalLineTo(136f)
                verticalLineTo(136f)
                horizontalLineToRelative(16f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, 64f)
                close()
            }
        }.build()
        return _CurrencyDollar!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyDollar: ImageVector? = null
