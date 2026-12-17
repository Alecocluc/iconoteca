package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentHeaderArrowDown24: ImageVector
    get() {
        if (_DocumentHeaderArrowDown24 != null) {
            return _DocumentHeaderArrowDown24!!
        }
        _DocumentHeaderArrowDown24 = ImageVector.Builder(
            name = "DocumentHeaderArrowDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(20f, 4.1f)
                arcTo(2.25f, 2.25f, 0f, false, false, 17.74f, 2f)
                horizontalLineTo(6.1f)
                arcTo(2.25f, 2.25f, 0f, false, false, 4f, 4.26f)
                verticalLineTo(19.9f)
                arcTo(2.25f, 2.25f, 0f, false, false, 6.26f, 22f)
                horizontalLineToRelative(6.56f)
                arcToRelative(6.52f, 6.52f, 0f, false, true, -1.08f, -1.5f)
                horizontalLineTo(6.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.65f, -0.75f)
                verticalLineTo(4.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.65f)
                horizontalLineToRelative(11.6f)
                curveToRelative(0.37f, 0.06f, 0.65f, 0.37f, 0.65f, 0.75f)
                verticalLineToRelative(6.83f)
                curveToRelative(0.52f, 0.08f, 1.03f, 0.22f, 1.5f, 0.42f)
                verticalLineTo(4.1f)
                close()
                moveToRelative(3f, 13.4f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-5f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4.8f)
                lineToRelative(-1.65f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(18f, 19.29f)
                verticalLineTo(14.5f)
                close()
            }
        }.build()
        return _DocumentHeaderArrowDown24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentHeaderArrowDown24: ImageVector? = null
