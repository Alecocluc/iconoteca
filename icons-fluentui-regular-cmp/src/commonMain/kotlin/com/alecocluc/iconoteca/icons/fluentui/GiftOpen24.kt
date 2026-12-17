package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GiftOpen24: ImageVector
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
                moveTo(16f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveTo(8f, 9.5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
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
                moveToRelative(11.5f, -5.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(0.75f)
                horizontalLineTo(21f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-0.75f)
                verticalLineTo(8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-0.75f)
                horizontalLineTo(18f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.75f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(-14f, 8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.17f, -0.62f)
                lineToRelative(-3f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.84f, 1.24f)
                lineTo(4f, 14.15f)
                verticalLineToRelative(4.6f)
                curveTo(4f, 20.55f, 5.46f, 22f, 7.25f, 22f)
                horizontalLineToRelative(9.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-4.6f)
                lineToRelative(1.83f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.84f, -1.24f)
                lineToRelative(-3f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.17f, 0.62f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _GiftOpen24!!
    }

@Suppress("ObjectPropertyName")
private var _GiftOpen24: ImageVector? = null
