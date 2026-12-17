package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallProhibited16: ImageVector
    get() {
        if (_CallProhibited16 != null) {
            return _CallProhibited16!!
        }
        _CallProhibited16 = ImageVector.Builder(
            name = "CallProhibited16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.76f, 5.43f)
                lineToRelative(-0.3f, -1.51f)
                arcTo(10.3f, 10.3f, 0f, false, false, 8f, 3.75f)
                arcToRelative(7.22f, 7.22f, 0f, false, false, -1.45f, 0.17f)
                lineToRelative(-0.3f, 1.51f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.2f, 1.18f)
                lineToRelative(-0.68f, 0.13f)
                arcToRelative(2f, 2f, 0f, false, true, -2.3f, -1.52f)
                lineTo(2f, 4.92f)
                curveToRelative(-0.26f, -1.12f, 0.16f, -2.39f, 1.32f, -2.91f)
                arcToRelative(11.47f, 11.47f, 0f, false, true, 9.4f, 0f)
                curveToRelative(1.14f, 0.52f, 1.55f, 1.78f, 1.29f, 2.9f)
                lineToRelative(-0.07f, 0.3f)
                arcToRelative(2f, 2f, 0f, false, true, -2.3f, 1.53f)
                lineToRelative(-0.68f, -0.13f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.2f, -1.18f)
                close()
                moveTo(8f, 15f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(3f, 3f, 0f, false, false, 2.45f, -4.74f)
                lineToRelative(-4.19f, 4.19f)
                curveToRelative(0.5f, 0.34f, 1.1f, 0.55f, 1.74f, 0.55f)
                close()
                moveToRelative(-2.45f, -1.26f)
                lineToRelative(4.19f, -4.19f)
                arcToRelative(3f, 3f, 0f, false, false, -4.18f, 4.18f)
                close()
            }
        }.build()
        return _CallProhibited16!!
    }

@Suppress("ObjectPropertyName")
private var _CallProhibited16: ImageVector? = null
