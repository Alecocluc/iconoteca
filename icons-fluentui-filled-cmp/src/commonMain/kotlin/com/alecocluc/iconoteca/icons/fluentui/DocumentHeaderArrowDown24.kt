package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentHeaderArrowDown24: ImageVector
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
                moveTo(17.75f, 2f)
                curveToRelative(1.2f, 0f, 2.17f, 0.93f, 2.24f, 2.1f)
                lineToRelative(0.01f, 0.15f)
                verticalLineToRelative(7.25f)
                arcTo(6.5f, 6.5f, 0f, false, false, 12.81f, 22f)
                horizontalLineTo(6.25f)
                curveToRelative(-1.2f, 0f, -2.17f, -0.93f, -2.24f, -2.1f)
                lineTo(4f, 19.75f)
                verticalLineTo(4.25f)
                curveToRelative(0f, -1.2f, 0.93f, -2.17f, 2.1f, -2.24f)
                lineTo(6.25f, 2f)
                horizontalLineToRelative(11.5f)
                close()
                moveTo(8.51f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(23f, 17.5f)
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
