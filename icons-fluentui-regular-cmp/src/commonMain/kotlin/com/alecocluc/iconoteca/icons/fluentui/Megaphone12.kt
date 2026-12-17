package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Megaphone12: ImageVector
    get() {
        if (_Megaphone12 != null) {
            return _Megaphone12!!
        }
        _Megaphone12 = ImageVector.Builder(
            name = "Megaphone12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 2.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.04f, -1.4f)
                lineToRelative(-7f, 2.69f)
                arcTo(1.5f, 1.5f, 0f, false, false, 1f, 5.19f)
                verticalLineToRelative(1.08f)
                curveToRelative(0f, 0.65f, 0.42f, 1.23f, 1.04f, 1.43f)
                lineTo(3f, 8f)
                verticalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, false, 3.98f, 0.27f)
                lineToRelative(2.06f, 0.66f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11f, 8.5f)
                verticalLineToRelative(-6f)
                close()
                moveTo(6f, 8.96f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineToRelative(-0.68f)
                lineToRelative(2f, 0.64f)
                close()
                moveToRelative(3.32f, -6.92f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.68f, 0.46f)
                verticalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.65f, 0.48f)
                lineToRelative(-7f, -2.23f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2f, 6.27f)
                verticalLineTo(5.19f)
                curveToRelative(0f, -0.2f, 0.13f, -0.4f, 0.32f, -0.47f)
                lineToRelative(7f, -2.68f)
                close()
            }
        }.build()
        return _Megaphone12!!
    }

@Suppress("ObjectPropertyName")
private var _Megaphone12: ImageVector? = null
