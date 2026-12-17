package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonCircleOff32: ImageVector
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
                moveToRelative(4.54f, 5.95f)
                arcToRelative(12f, 12f, 0f, false, false, 16.9f, 16.9f)
                lineToRelative(-2.55f, -2.54f)
                arcTo(7.56f, 7.56f, 0f, false, true, 16f, 24.5f)
                curveToRelative(-3.87f, 0f, -7f, -2.43f, -7f, -6.07f)
                arcTo(2.43f, 2.43f, 0f, false, true, 11.43f, 16f)
                horizontalLineToRelative(3.16f)
                lineTo(6.84f, 8.25f)
                close()
                moveTo(16f, 2f)
                arcToRelative(14f, 14f, 0f, false, true, 11.5f, 21.97f)
                lineToRelative(-1.43f, -1.44f)
                arcToRelative(12f, 12f, 0f, false, false, -16.6f, -16.6f)
                lineTo(8.03f, 4.5f)
                arcTo(13.94f, 13.94f, 0f, false, true, 16f, 2f)
                close()
                moveToRelative(4.57f, 14f)
                arcTo(2.43f, 2.43f, 0f, false, true, 23f, 18.43f)
                curveToRelative(0f, 0.33f, -0.03f, 0.65f, -0.08f, 0.96f)
                lineTo(19.54f, 16f)
                horizontalLineToRelative(1.03f)
                close()
                moveTo(16f, 7f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 1.65f, 7.12f)
                lineTo(12.63f, 9.1f)
                arcTo(3.75f, 3.75f, 0f, false, true, 16f, 7f)
                close()
            }
        }.build()
        return _PersonCircleOff32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCircleOff32: ImageVector? = null
