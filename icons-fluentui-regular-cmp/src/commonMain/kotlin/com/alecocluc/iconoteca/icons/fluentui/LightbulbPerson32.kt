package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LightbulbPerson32: ImageVector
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
                moveTo(8f, 12f)
                arcToRelative(8f, 8f, 0f, true, true, 13.3f, 5.99f)
                curveToRelative(-0.32f, 0.29f, -0.63f, 0.64f, -0.86f, 1.05f)
                arcToRelative(9.96f, 9.96f, 0f, false, false, -8.88f, 0f)
                arcToRelative(4.3f, 4.3f, 0f, false, false, -0.87f, -1.05f)
                arcTo(7.98f, 7.98f, 0f, false, true, 8f, 12f)
                close()
                moveToRelative(4.17f, 8.97f)
                arcToRelative(7.96f, 7.96f, 0f, false, true, 7.66f, 0f)
                lineTo(19.36f, 23f)
                horizontalLineToRelative(-6.72f)
                lineToRelative(-0.47f, -2.03f)
                close()
                moveToRelative(1.36f, 5.87f)
                lineTo(13.1f, 25f)
                horizontalLineToRelative(5.8f)
                lineToRelative(-0.43f, 1.84f)
                arcTo(1.5f, 1.5f, 0f, false, true, 17.01f, 28f)
                horizontalLineTo(15f)
                curveToRelative(-0.7f, 0f, -1.3f, -0.48f, -1.46f, -1.16f)
                close()
                moveTo(16f, 2f)
                arcToRelative(10f, 10f, 0f, false, false, -6.64f, 17.48f)
                curveToRelative(0.35f, 0.3f, 0.57f, 0.65f, 0.64f, 0.99f)
                lineToRelative(1.58f, 6.82f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.4f, 2.71f)
                horizontalLineToRelative(2.03f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.41f, -2.71f)
                lineTo(22f, 20.47f)
                curveToRelative(0.07f, -0.34f, 0.3f, -0.68f, 0.64f, -0.99f)
                arcTo(10f, 10f, 0f, false, false, 16f, 2f)
                close()
                moveToRelative(-2.5f, 10f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveTo(16f, 7.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
            }
        }.build()
        return _LightbulbPerson32!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbPerson32: ImageVector? = null
