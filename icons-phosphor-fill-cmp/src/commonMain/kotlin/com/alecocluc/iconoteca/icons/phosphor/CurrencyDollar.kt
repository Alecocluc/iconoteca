package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CurrencyDollar: ImageVector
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
            ) {
                moveTo(116f, 80f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(40f)
                horizontalLineToRelative(-4f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, -40f)
                close()
                moveToRelative(32f, 56f)
                horizontalLineTo(136f)
                verticalLineToRelative(40f)
                horizontalLineToRelative(12f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -40f)
                close()
                moveToRelative(84f, -8f)
                arcTo(104f, 104f, 0f, true, true, 128f, 24f)
                arcTo(104.11f, 104.11f, 0f, false, true, 232f, 128f)
                close()
                moveToRelative(-48f, 28f)
                arcToRelative(36f, 36f, 0f, false, false, -36f, -36f)
                horizontalLineTo(136f)
                verticalLineTo(80f)
                horizontalLineToRelative(4f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcToRelative(36f, 36f, 0f, false, false, -36f, -36f)
                horizontalLineToRelative(-4f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-4f)
                arcToRelative(36f, 36f, 0f, false, false, 0f, 72f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(40f)
                horizontalLineToRelative(-8f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, 36f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(12f)
                arcTo(36f, 36f, 0f, false, false, 184f, 156f)
                close()
            }
        }.build()
        return _CurrencyDollar!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyDollar: ImageVector? = null
