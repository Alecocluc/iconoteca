package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BinFull24: ImageVector
    get() {
        if (_BinFull24 != null) {
            return _BinFull24!!
        }
        _BinFull24 = ImageVector.Builder(
            name = "BinFull24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.38f, 2.34f)
                curveToRelative(0.22f, 0.35f, 0.12f, 0.82f, -0.22f, 1.04f)
                lineTo(5.3f, 11f)
                horizontalLineToRelative(4.2f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(3.25f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(3f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(11f)
                horizontalLineToRelative(0.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 18.75f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.26f, 0.13f, -0.5f, 0.34f, -0.63f)
                lineToRelative(14f, -9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.04f, 0.22f)
                close()
                moveTo(19.5f, 11f)
                verticalLineTo(7.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineTo(11f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(-5f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-3.25f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineTo(11f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(-11f, 1.5f)
                verticalLineToRelative(6.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(12.5f)
                horizontalLineToRelative(-17f)
                close()
            }
        }.build()
        return _BinFull24!!
    }

@Suppress("ObjectPropertyName")
private var _BinFull24: ImageVector? = null
