package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SendClock32: ImageVector
    get() {
        if (_SendClock32 != null) {
            return _SendClock32!!
        }
        _SendClock32 = ImageVector.Builder(
            name = "SendClock32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.08f, 3.97f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.1f, -1.8f)
                lineToRelative(25f, 12.49f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.49f, 2.3f)
                arcTo(8.98f, 8.98f, 0f, false, false, 23.4f, 14f)
                lineTo(4.35f, 4.48f)
                lineTo(7.73f, 15f)
                horizontalLineToRelative(11.14f)
                arcToRelative(9.04f, 9.04f, 0f, false, false, -2.58f, 2f)
                horizontalLineTo(7.73f)
                lineTo(4.35f, 27.52f)
                lineTo(14f, 22.69f)
                arcToRelative(9.2f, 9.2f, 0f, false, false, 0.18f, 2.14f)
                lineToRelative(-10.01f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.1f, -1.8f)
                lineTo(5.95f, 16f)
                lineTo(2.08f, 3.97f)
                close()
                moveTo(23f, 30.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, 15f)
                close()
                moveTo(22.75f, 18f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineTo(23.5f)
                verticalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _SendClock32!!
    }

@Suppress("ObjectPropertyName")
private var _SendClock32: ImageVector? = null
