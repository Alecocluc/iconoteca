package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonCircleOff28: ImageVector
    get() {
        if (_PersonCircleOff28 != null) {
            return _PersonCircleOff28!!
        }
        _PersonCircleOff28 = ImageVector.Builder(
            name = "PersonCircleOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.22f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(22.5f, 22.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(21.94f, 23f)
                arcTo(12f, 12f, 0f, false, true, 5f, 6.07f)
                lineTo(2.21f, 3.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(10.14f, 14f)
                curveTo(8.96f, 14f, 8f, 14.96f, 8f, 16.14f)
                curveToRelative(0f, 3.22f, 2.69f, 5.36f, 6f, 5.36f)
                arcToRelative(6.3f, 6.3f, 0f, false, false, 4.61f, -1.83f)
                lineTo(12.94f, 14f)
                horizontalLineToRelative(-2.8f)
                close()
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, false, true, 9.92f, 18.75f)
                lineToRelative(-3.96f, -3.97f)
                curveToRelative(0.03f, -0.2f, 0.04f, -0.42f, 0.04f, -0.64f)
                curveToRelative(0f, -1.18f, -0.96f, -2.14f, -2.14f, -2.14f)
                horizontalLineToRelative(-0.68f)
                lineToRelative(-1.8f, -1.8f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, -4.33f, -4.32f)
                lineToRelative(-3.8f, -3.8f)
                arcTo(11.94f, 11.94f, 0f, false, true, 14f, 2f)
                close()
            }
        }.build()
        return _PersonCircleOff28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCircleOff28: ImageVector? = null
