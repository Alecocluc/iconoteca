package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShareIos24: ImageVector
    get() {
        if (_ShareIos24 != null) {
            return _ShareIos24!!
        }
        _ShareIos24 = ImageVector.Builder(
            name = "ShareIos24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.53f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineTo(6.22f, 7.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(3.97f, -3.97f)
                verticalLineToRelative(10.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(4.56f)
                lineToRelative(3.97f, 3.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-5.25f, -5.25f)
                close()
                moveTo(3.75f, 11f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _ShareIos24!!
    }

@Suppress("ObjectPropertyName")
private var _ShareIos24: ImageVector? = null
