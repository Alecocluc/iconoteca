package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LightbulbPerson24: ImageVector
    get() {
        if (_LightbulbPerson24 != null) {
            return _LightbulbPerson24!!
        }
        _LightbulbPerson24 = ImageVector.Builder(
            name = "LightbulbPerson24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.42f, 19.5f)
                lineToRelative(-0.17f, 0.76f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2.02f, 1.73f)
                lineToRelative(-0.17f, 0.01f)
                horizontalLineToRelative(-2.12f)
                curveToRelative(-0.99f, 0f, -1.85f, -0.65f, -2.14f, -1.58f)
                lineToRelative(-0.05f, -0.16f)
                lineToRelative(-0.17f, -0.76f)
                horizontalLineToRelative(6.84f)
                close()
                moveToRelative(0.35f, -1.5f)
                lineToRelative(0.2f, -0.9f)
                arcToRelative(5.73f, 5.73f, 0f, false, false, -7.95f, 0f)
                lineToRelative(0.21f, 0.9f)
                horizontalLineToRelative(7.54f)
                close()
                moveTo(12f, 14f)
                curveToRelative(-1.64f, 0f, -3.14f, 0.54f, -4.36f, 1.45f)
                lineToRelative(-0.05f, -0.23f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.07f, -0.13f)
                curveToRelative(-1.83f, -1.75f, -2.77f, -3.7f, -2.77f, -5.84f)
                arcToRelative(7.25f, 7.25f, 0f, true, true, 14.5f, 0f)
                curveToRelative(0f, 2.14f, -0.94f, 4.1f, -2.77f, 5.84f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.07f, 0.13f)
                lineToRelative(-0.05f, 0.24f)
                arcTo(7.22f, 7.22f, 0f, false, false, 12f, 14f)
                close()
                moveToRelative(-1.75f, -4.75f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.5f, 0f)
                close()
                moveTo(12f, 6f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 0f, 6.5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 12f, 6f)
                close()
            }
        }.build()
        return _LightbulbPerson24!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbPerson24: ImageVector? = null
