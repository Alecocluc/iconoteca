package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GiftOpen24: ImageVector
    get() {
        if (_GiftOpen24 != null) {
            return _GiftOpen24!!
        }
        _GiftOpen24 = ImageVector.Builder(
            name = "GiftOpen24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 3f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveTo(8f, 9.5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                curveTo(16.25f, 7.35f, 13.9f, 5f, 11f, 5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                close()
                moveToRelative(1.17f, 4.63f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 1.08f, 3.12f)
                arcTo(7f, 7f, 0f, false, false, 17.03f, 12f)
                horizontalLineToRelative(1.46f)
                curveToRelative(0.64f, 0f, 1.27f, 0.19f, 1.8f, 0.55f)
                lineToRelative(2.38f, 1.58f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -0.84f, 1.24f)
                lineTo(20f, 14.15f)
                verticalLineToRelative(4.6f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-9.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 18.75f)
                verticalLineToRelative(-4.6f)
                lineToRelative(-1.83f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -0.84f, -1.24f)
                lineToRelative(2.37f, -1.58f)
                arcTo(3.25f, 3.25f, 0f, false, true, 5.5f, 12f)
                horizontalLineToRelative(0.71f)
                arcToRelative(4.76f, 4.76f, 0f, false, false, 2.96f, 2.13f)
                close()
                moveTo(20.25f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(0.75f)
                horizontalLineTo(18f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(0.75f)
                verticalLineTo(8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.75f)
                horizontalLineTo(21f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.75f)
                verticalLineTo(5f)
                close()
            }
        }.build()
        return _GiftOpen24!!
    }

@Suppress("ObjectPropertyName")
private var _GiftOpen24: ImageVector? = null
