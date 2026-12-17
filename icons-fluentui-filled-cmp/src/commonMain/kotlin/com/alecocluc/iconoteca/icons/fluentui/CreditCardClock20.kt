package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CreditCardClock20: ImageVector
    get() {
        if (_CreditCardClock20 != null) {
            return _CreditCardClock20!!
        }
        _CreditCardClock20 = ImageVector.Builder(
            name = "CreditCardClock20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 4f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18f, 6.75f)
                verticalLineTo(8f)
                horizontalLineTo(2f)
                verticalLineTo(6.75f)
                close()
                moveTo(9.2f, 16f)
                horizontalLineTo(4.76f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 13.25f)
                verticalLineTo(9f)
                horizontalLineToRelative(12.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -5.3f, 7f)
                close()
                moveToRelative(9.8f, -1.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(14.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _CreditCardClock20!!
    }

@Suppress("ObjectPropertyName")
private var _CreditCardClock20: ImageVector? = null
