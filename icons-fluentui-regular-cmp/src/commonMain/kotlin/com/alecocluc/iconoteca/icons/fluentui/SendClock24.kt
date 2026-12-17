package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SendClock24: ImageVector
    get() {
        if (_SendClock24 != null) {
            return _SendClock24!!
        }
        _SendClock24 = ImageVector.Builder(
            name = "SendClock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.3f, 3.27f)
                lineTo(5.7f, 12f)
                lineToRelative(-3.4f, 8.73f)
                lineToRelative(-0.03f, 0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 0.84f)
                lineToRelative(7.68f, -3.84f)
                arcToRelative(6.59f, 6.59f, 0f, false, true, 0.14f, -1.75f)
                lineTo(4.4f, 19.46f)
                lineToRelative(2.61f, -6.71f)
                horizontalLineToRelative(6.05f)
                curveToRelative(0.4f, -0.37f, 0.83f, -0.68f, 1.3f, -0.94f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.72f, -0.56f)
                horizontalLineTo(7f)
                lineToRelative(-2.6f, -6.71f)
                lineTo(17.32f, 11f)
                horizontalLineToRelative(0.17f)
                curveToRelative(1.55f, 0f, 2.98f, 0.54f, 4.1f, 1.45f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.27f, -1.12f)
                lineToRelative(-18f, -9f)
                lineToRelative(-0.09f, -0.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.94f, 0.98f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveTo(17.5f, 14f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _SendClock24!!
    }

@Suppress("ObjectPropertyName")
private var _SendClock24: ImageVector? = null
