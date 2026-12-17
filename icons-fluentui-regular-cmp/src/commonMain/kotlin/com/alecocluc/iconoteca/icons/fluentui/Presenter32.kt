package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Presenter32: ImageVector
    get() {
        if (_Presenter32 != null) {
            return _Presenter32!!
        }
        _Presenter32 = ImageVector.Builder(
            name = "Presenter32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27f, 16f)
                arcToRelative(1f, 1f, 0f, false, true, 0.7f, 1.7f)
                lineTo(21f, 24.42f)
                verticalLineToRelative(2.34f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-3.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 11f, 26.75f)
                verticalLineToRelative(-2.34f)
                lineToRelative(-6.7f, -6.7f)
                arcTo(1f, 1f, 0f, false, true, 5f, 16f)
                horizontalLineToRelative(22f)
                close()
                moveToRelative(-14.3f, 7.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.3f, 0.7f)
                verticalLineToRelative(2.75f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(24f)
                arcToRelative(1f, 1f, 0f, false, true, 0.3f, -0.7f)
                lineToRelative(5.29f, -5.3f)
                horizontalLineTo(7.4f)
                lineToRelative(5.3f, 5.3f)
                close()
                moveTo(18.26f, 11f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(0.25f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-4.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(0.25f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(4.5f)
                close()
                moveTo(16f, 2f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 0f, 7.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 16f, 2f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, 3.5f)
                arcTo(1.75f, 1.75f, 0f, false, false, 16f, 4f)
                close()
            }
        }.build()
        return _Presenter32!!
    }

@Suppress("ObjectPropertyName")
private var _Presenter32: ImageVector? = null
