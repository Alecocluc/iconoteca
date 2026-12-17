package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CreditCardPerson24: ImageVector
    get() {
        if (_CreditCardPerson24 != null) {
            return _CreditCardPerson24!!
        }
        _CreditCardPerson24 = ImageVector.Builder(
            name = "CreditCardPerson24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 8.25f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(20f)
                verticalLineTo(8.25f)
                curveTo(22f, 6.45f, 20.54f, 5f, 18.75f, 5f)
                horizontalLineTo(5.25f)
                close()
                moveTo(2f, 15.75f)
                verticalLineTo(11f)
                horizontalLineToRelative(16.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.45f, 6f)
                horizontalLineToRelative(-0.28f)
                curveToRelative(-1.26f, 0f, -2.33f, 0.84f, -2.66f, 2f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 15.75f)
                close()
                moveToRelative(19f, -1.25f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(2f, 5.38f)
                curveToRelative(0f, 1.55f, -1.29f, 3.12f, -4.5f, 3.12f)
                reflectiveCurveTo(14f, 21.44f, 14f, 19.87f)
                verticalLineToRelative(-0.1f)
                curveToRelative(0f, -0.98f, 0.8f, -1.77f, 1.77f, -1.77f)
                horizontalLineToRelative(5.46f)
                curveToRelative(0.98f, 0f, 1.77f, 0.8f, 1.77f, 1.77f)
                verticalLineToRelative(0.1f)
                close()
            }
        }.build()
        return _CreditCardPerson24!!
    }

@Suppress("ObjectPropertyName")
private var _CreditCardPerson24: ImageVector? = null
