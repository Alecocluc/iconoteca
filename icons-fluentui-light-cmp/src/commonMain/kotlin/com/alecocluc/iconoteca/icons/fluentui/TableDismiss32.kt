package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.TableDismiss32: ImageVector
    get() {
        if (_TableDismiss32 != null) {
            return _TableDismiss32!!
        }
        _TableDismiss32 = ImageVector.Builder(
            name = "TableDismiss32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(8.88f)
                arcToRelative(9.03f, 9.03f, 0f, false, false, -1f, -0.68f)
                verticalLineTo(12f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(2.85f)
                curveToRelative(-0.34f, 0.1f, -0.68f, 0.22f, -1f, 0.36f)
                verticalLineTo(12f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(3.2f)
                curveToRelative(-0.13f, 0.32f, -0.25f, 0.66f, -0.35f, 1f)
                horizontalLineTo(12f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(3.7f)
                curveToRelative(0.2f, 0.35f, 0.43f, 0.68f, 0.68f, 1f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                close()
                moveTo(4f, 21f)
                verticalLineToRelative(3.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7.5f, 28f)
                horizontalLineTo(11f)
                verticalLineToRelative(-7f)
                horizontalLineTo(4f)
                close()
                moveToRelative(0f, -1f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-8f)
                horizontalLineTo(4f)
                verticalLineToRelative(8f)
                close()
                moveTo(7.5f, 4f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 7.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(7f)
                verticalLineTo(4f)
                horizontalLineTo(7.5f)
                close()
                moveTo(20f, 4f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(8f)
                verticalLineTo(4f)
                close()
                moveToRelative(1f, 0f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(7f)
                verticalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 24.5f, 4f)
                horizontalLineTo(21f)
                close()
                moveToRelative(2.5f, 12f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveToRelative(2.72f, 3.72f)
                lineToRelative(-2.72f, 2.72f)
                lineToRelative(-2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.72f, 2.72f)
                lineToRelative(-2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(2.72f, -2.72f)
                lineToRelative(2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-2.72f, -2.72f)
                lineToRelative(2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                close()
            }
        }.build()
        return _TableDismiss32!!
    }

@Suppress("ObjectPropertyName")
private var _TableDismiss32: ImageVector? = null
