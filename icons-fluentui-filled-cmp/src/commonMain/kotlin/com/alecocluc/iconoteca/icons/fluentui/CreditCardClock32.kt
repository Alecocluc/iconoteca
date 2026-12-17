package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CreditCardClock32: ImageVector
    get() {
        if (_CreditCardClock32 != null) {
            return _CreditCardClock32!!
        }
        _CreditCardClock32 = ImageVector.Builder(
            name = "CreditCardClock32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 9.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(28f)
                verticalLineTo(9.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 25.5f, 5f)
                horizontalLineToRelative(-19f)
                close()
                moveTo(2f, 22.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(4.34f)
                arcTo(9f, 9f, 0f, false, false, 14.94f, 27f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 22.5f)
                close()
                moveToRelative(21f, 8f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, 15f)
                close()
                moveTo(22.75f, 18f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(23.5f)
                verticalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _CreditCardClock32!!
    }

@Suppress("ObjectPropertyName")
private var _CreditCardClock32: ImageVector? = null
