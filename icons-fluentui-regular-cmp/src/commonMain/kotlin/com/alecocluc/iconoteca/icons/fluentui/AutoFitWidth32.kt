package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AutoFitWidth32: ImageVector
    get() {
        if (_AutoFitWidth32 != null) {
            return _AutoFitWidth32!!
        }
        _AutoFitWidth32 = ImageVector.Builder(
            name = "AutoFitWidth32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(24f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(-8.7f, 5.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.08f, 1.33f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-4f, 4f)
                lineToRelative(-0.08f, 0.07f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.41f)
                lineToRelative(0.06f, -0.08f)
                lineTo(21.6f, 17f)
                horizontalLineTo(10.4f)
                lineToRelative(2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, 1.4f)
                lineToRelative(-4f, -4f)
                lineToRelative(-0.06f, -0.07f)
                arcToRelative(1f, 1f, 0f, false, true, 0.06f, -1.34f)
                lineToRelative(4f, -4f)
                lineToRelative(0.08f, -0.07f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.41f)
                lineToRelative(-0.06f, 0.08f)
                lineTo(10.4f, 15f)
                horizontalLineTo(21.6f)
                lineToRelative(-2.3f, -2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                close()
            }
        }.build()
        return _AutoFitWidth32!!
    }

@Suppress("ObjectPropertyName")
private var _AutoFitWidth32: ImageVector? = null
