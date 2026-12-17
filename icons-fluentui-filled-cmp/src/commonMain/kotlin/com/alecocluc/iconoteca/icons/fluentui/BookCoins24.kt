package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookCoins24: ImageVector
    get() {
        if (_BookCoins24 != null) {
            return _BookCoins24!!
        }
        _BookCoins24 = ImageVector.Builder(
            name = "BookCoins24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 2f)
                horizontalLineTo(18f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(14.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(5.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(13.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 19.5f)
                verticalLineToRelative(-15f)
                close()
                moveToRelative(6.2f, 2.96f)
                curveTo(9.62f, 7.74f, 9f, 8.24f, 9f, 9f)
                reflectiveCurveToRelative(0.62f, 1.26f, 1.2f, 1.54f)
                curveToRelative(0.62f, 0.3f, 1.43f, 0.46f, 2.3f, 0.46f)
                curveToRelative(0.87f, 0f, 1.68f, -0.17f, 2.3f, -0.46f)
                curveToRelative(0.58f, -0.28f, 1.2f, -0.78f, 1.2f, -1.54f)
                reflectiveCurveToRelative(-0.62f, -1.26f, -1.2f, -1.54f)
                arcTo(5.46f, 5.46f, 0f, false, false, 12.5f, 7f)
                curveToRelative(-0.87f, 0f, -1.68f, 0.17f, -2.3f, 0.46f)
                close()
                moveTo(16f, 10.9f)
                arcTo(5.58f, 5.58f, 0f, false, true, 12.5f, 12f)
                arcTo(5.58f, 5.58f, 0f, false, true, 9f, 10.89f)
                verticalLineTo(11f)
                curveToRelative(0f, 1.1f, 1.57f, 2f, 3.5f, 2f)
                reflectiveCurveToRelative(3.5f, -0.9f, 3.5f, -2f)
                verticalLineToRelative(-0.11f)
                close()
                moveTo(12.5f, 14f)
                arcTo(5.58f, 5.58f, 0f, false, true, 9f, 12.89f)
                verticalLineTo(13f)
                curveToRelative(0f, 1.1f, 1.57f, 2f, 3.5f, 2f)
                reflectiveCurveToRelative(3.5f, -0.9f, 3.5f, -2f)
                verticalLineToRelative(-0.11f)
                arcTo(5.58f, 5.58f, 0f, false, true, 12.5f, 14f)
                close()
            }
        }.build()
        return _BookCoins24!!
    }

@Suppress("ObjectPropertyName")
private var _BookCoins24: ImageVector? = null
