package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonCircleOff32: ImageVector
    get() {
        if (_PersonCircleOff32 != null) {
            return _PersonCircleOff32!!
        }
        _PersonCircleOff32 = ImageVector.Builder(
            name = "PersonCircleOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(26f, 26f)
                arcToRelative(1f, 1f, 0f, true, true, -1.4f, 1.4f)
                lineToRelative(-3.13f, -3.12f)
                arcTo(14f, 14f, 0f, false, true, 5.42f, 6.83f)
                lineTo(2.29f, 3.71f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                close()
                moveTo(11.42f, 16f)
                arcTo(2.43f, 2.43f, 0f, false, false, 9f, 18.43f)
                curveToRelative(0f, 3.64f, 3.13f, 6.07f, 7f, 6.07f)
                curveToRelative(2.06f, 0f, 3.91f, -0.7f, 5.2f, -1.9f)
                lineTo(14.58f, 16f)
                horizontalLineToRelative(-3.16f)
                close()
                moveTo(16f, 2f)
                arcToRelative(14f, 14f, 0f, false, true, 11.5f, 21.97f)
                lineToRelative(-4.58f, -4.58f)
                curveToRelative(0.05f, -0.31f, 0.08f, -0.63f, 0.08f, -0.96f)
                arcTo(2.43f, 2.43f, 0f, false, false, 20.57f, 16f)
                horizontalLineToRelative(-1.03f)
                lineToRelative(-1.89f, -1.88f)
                arcToRelative(3.75f, 3.75f, 0f, true, false, -5.02f, -5.02f)
                lineToRelative(-4.6f, -4.61f)
                arcTo(13.94f, 13.94f, 0f, false, true, 16f, 2f)
                close()
            }
        }.build()
        return _PersonCircleOff32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCircleOff32: ImageVector? = null
