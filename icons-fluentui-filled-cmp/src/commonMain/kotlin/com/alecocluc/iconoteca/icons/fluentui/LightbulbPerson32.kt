package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LightbulbPerson32: ImageVector
    get() {
        if (_LightbulbPerson32 != null) {
            return _LightbulbPerson32!!
        }
        _LightbulbPerson32 = ImageVector.Builder(
            name = "LightbulbPerson32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                arcToRelative(10f, 10f, 0f, false, false, -6.64f, 17.48f)
                curveToRelative(0.22f, 0.2f, 0.4f, 0.4f, 0.5f, 0.62f)
                arcToRelative(9.96f, 9.96f, 0f, false, true, 12.27f, 0f)
                curveToRelative(0.12f, -0.21f, 0.29f, -0.42f, 0.5f, -0.62f)
                arcTo(10f, 10f, 0f, false, false, 16f, 2f)
                close()
                moveToRelative(5.58f, 20.27f)
                arcToRelative(7.97f, 7.97f, 0f, false, false, -11.16f, 0f)
                lineToRelative(0.4f, 1.73f)
                horizontalLineToRelative(10.36f)
                lineToRelative(0.4f, -1.73f)
                close()
                moveTo(11.28f, 26f)
                lineToRelative(0.3f, 1.29f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.4f, 2.71f)
                horizontalLineToRelative(2.03f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.41f, -2.71f)
                lineToRelative(0.3f, -1.29f)
                horizontalLineToRelative(-9.44f)
                close()
                moveTo(16f, 9.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveTo(11.5f, 12f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
            }
        }.build()
        return _LightbulbPerson32!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbPerson32: ImageVector? = null
