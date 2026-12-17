package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RemixAdd16: ImageVector
    get() {
        if (_RemixAdd16 != null) {
            return _RemixAdd16!!
        }
        _RemixAdd16 = ImageVector.Builder(
            name = "RemixAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(8f)
                arcToRelative(7.03f, 7.03f, 0f, false, true, 6.84f, 5.5f)
                arcTo(7f, 7f, 0f, false, true, 12.9f, 13f)
                horizontalLineToRelative(-1.58f)
                arcTo(6f, 6f, 0f, false, false, 8f, 2f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(1f, 8f)
                arcToRelative(7f, 7f, 0f, false, false, 7f, 7f)
                horizontalLineToRelative(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(8f)
                arcToRelative(6.02f, 6.02f, 0f, false, true, -6f, -6f)
                arcToRelative(6f, 6f, 0f, false, true, 2.68f, -5f)
                horizontalLineTo(3.1f)
                arcTo(6.98f, 6.98f, 0f, false, false, 1f, 8f)
                close()
                moveToRelative(7f, -3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _RemixAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _RemixAdd16: ImageVector? = null
