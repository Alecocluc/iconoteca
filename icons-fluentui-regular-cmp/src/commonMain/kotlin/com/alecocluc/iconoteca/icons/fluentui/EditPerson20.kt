package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EditPerson20: ImageVector
    get() {
        if (_EditPerson20 != null) {
            return _EditPerson20!!
        }
        _EditPerson20 = ImageVector.Builder(
            name = "EditPerson20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.18f, 2.93f)
                arcToRelative(2.97f, 2.97f, 0f, false, false, -4.26f, -0.06f)
                lineToRelative(-9.37f, 9.38f)
                curveToRelative(-0.33f, 0.33f, -0.56f, 0.74f, -0.66f, 1.2f)
                lineToRelative(-0.88f, 3.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, 0.6f)
                lineToRelative(3.93f, -0.87f)
                curveToRelative(0.46f, -0.1f, 0.9f, -0.34f, 1.23f, -0.68f)
                lineToRelative(4.06f, -4.06f)
                curveToRelative(-0.17f, -0.34f, -0.28f, -0.7f, -0.32f, -1.1f)
                lineToRelative(-4.45f, 4.45f)
                curveToRelative(-0.2f, 0.2f, -0.46f, 0.35f, -0.74f, 0.41f)
                lineToRelative(-3.16f, 0.7f)
                lineToRelative(0.7f, -3.18f)
                curveToRelative(0.07f, -0.27f, 0.2f, -0.51f, 0.4f, -0.7f)
                lineToRelative(8f, -8f)
                lineToRelative(2.78f, 2.8f)
                lineToRelative(-0.26f, 0.25f)
                curveToRelative(0.4f, 0.04f, 0.76f, 0.15f, 1.1f, 0.32f)
                lineToRelative(1.25f, -1.25f)
                arcToRelative(2.97f, 2.97f, 0f, false, false, 0.05f, -4.15f)
                close()
                moveToRelative(-3.55f, 0.65f)
                arcToRelative(1.97f, 1.97f, 0f, false, true, 2.8f, 2.8f)
                lineToRelative(-0.68f, 0.66f)
                lineToRelative(-2.8f, -2.79f)
                lineToRelative(0.68f, -0.67f)
                close()
                moveTo(16.5f, 11f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(1.5f, 4.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(11f, 16.75f, 11f, 15.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _EditPerson20!!
    }

@Suppress("ObjectPropertyName")
private var _EditPerson20: ImageVector? = null
