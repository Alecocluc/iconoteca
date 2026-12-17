package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonShield20: ImageVector
    get() {
        if (_PersonShield20 != null) {
            return _PersonShield20!!
        }
        _PersonShield20 = ImageVector.Builder(
            name = "PersonShield20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.12f, 10.14f)
                curveToRelative(0.2f, -0.19f, 0.56f, -0.19f, 0.76f, 0f)
                curveToRelative(0.5f, 0.49f, 1.48f, 1.26f, 2.68f, 1.42f)
                curveToRelative(0.24f, 0.03f, 0.44f, 0.2f, 0.44f, 0.44f)
                verticalLineToRelative(2.1f)
                curveToRelative(0f, 2.84f, -2.78f, 3.87f, -3.39f, 4.06f)
                arcToRelative(0.37f, 0.37f, 0f, false, true, -0.22f, 0f)
                curveToRelative(-0.6f, -0.19f, -3.39f, -1.22f, -3.39f, -4.05f)
                verticalLineTo(12f)
                curveToRelative(0f, -0.23f, 0.2f, -0.41f, 0.44f, -0.44f)
                arcToRelative(5.07f, 5.07f, 0f, false, false, 2.68f, -1.42f)
                close()
                moveToRelative(-3.63f, 0.86f)
                curveToRelative(-0.3f, 0.24f, -0.49f, 0.58f, -0.49f, 1f)
                verticalLineToRelative(2.1f)
                curveToRelative(0f, 1.66f, 0.79f, 2.82f, 1.67f, 3.6f)
                curveToRelative(-0.83f, 0.2f, -1.73f, 0.3f, -2.67f, 0.3f)
                arcToRelative(9.14f, 9.14f, 0f, false, true, -4.87f, -1.2f)
                arcTo(4.35f, 4.35f, 0f, false, true, 2f, 13f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(6.49f)
                close()
                moveTo(9f, 2f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
            }
        }.build()
        return _PersonShield20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonShield20: ImageVector? = null
