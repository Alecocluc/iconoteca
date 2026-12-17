package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonCircleOff28: ImageVector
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
                moveToRelative(3.84f, 4.9f)
                arcToRelative(10.5f, 10.5f, 0f, false, false, 14.8f, 14.8f)
                lineToRelative(-2.25f, -2.25f)
                arcTo(6.3f, 6.3f, 0f, false, true, 14f, 21.5f)
                curveToRelative(-3.31f, 0f, -6f, -2.14f, -6f, -5.36f)
                curveToRelative(0f, -1.18f, 0.96f, -2.14f, 2.14f, -2.14f)
                horizontalLineToRelative(2.8f)
                lineTo(6.06f, 7.12f)
                close()
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, false, true, 9.92f, 18.75f)
                lineToRelative(-1.08f, -1.09f)
                arcToRelative(10.5f, 10.5f, 0f, false, false, -14.5f, -14.5f)
                lineTo(7.25f, 4.08f)
                arcTo(11.94f, 11.94f, 0f, false, true, 14f, 2f)
                close()
                moveToRelative(3.86f, 12f)
                curveToRelative(1.18f, 0f, 2.14f, 0.96f, 2.14f, 2.14f)
                curveToRelative(0f, 0.22f, -0.01f, 0.43f, -0.04f, 0.64f)
                lineTo(17.18f, 14f)
                horizontalLineToRelative(0.68f)
                close()
                moveTo(14f, 6f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 1.37f, 6.2f)
                lineToRelative(-4.32f, -4.32f)
                arcTo(3.25f, 3.25f, 0f, false, true, 14f, 6f)
                close()
            }
        }.build()
        return _PersonCircleOff28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCircleOff28: ImageVector? = null
