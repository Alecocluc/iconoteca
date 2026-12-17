package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SearchShield20: ImageVector
    get() {
        if (_SearchShield20 != null) {
            return _SearchShield20!!
        }
        _SearchShield20 = ImageVector.Builder(
            name = "SearchShield20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 3f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 5.1f, 10.54f)
                lineToRelative(3.43f, 3.43f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 1.13f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-3.43f, -3.43f)
                arcTo(6.47f, 6.47f, 0f, false, true, 9.57f, 16f)
                curveToRelative(0.2f, -0.45f, 0.35f, -0.95f, 0.4f, -1.52f)
                arcToRelative(5f, 5f, 0f, true, false, -5.46f, -5.23f)
                lineToRelative(-0.08f, 0.06f)
                curveToRelative(-0.33f, 0.31f, -0.82f, 0.7f, -1.39f, 0.94f)
                curveTo(3.02f, 10f, 3f, 9.75f, 3f, 9.5f)
                arcTo(6.5f, 6.5f, 0f, false, true, 9.5f, 3f)
                close()
                moveToRelative(-4.38f, 7.04f)
                curveToRelative(0.2f, -0.2f, 0.56f, -0.2f, 0.76f, 0f)
                curveToRelative(0.5f, 0.48f, 1.48f, 1.25f, 2.68f, 1.4f)
                curveToRelative(0.24f, 0.04f, 0.44f, 0.22f, 0.44f, 0.45f)
                verticalLineToRelative(2.1f)
                curveToRelative(0f, 2.85f, -2.78f, 3.88f, -3.39f, 4.07f)
                arcToRelative(0.37f, 0.37f, 0f, false, true, -0.22f, 0f)
                curveTo(4.79f, 17.86f, 2f, 16.84f, 2f, 14f)
                verticalLineToRelative(-2.11f)
                curveToRelative(0f, -0.23f, 0.2f, -0.41f, 0.44f, -0.44f)
                arcToRelative(5.07f, 5.07f, 0f, false, false, 2.68f, -1.41f)
                close()
            }
        }.build()
        return _SearchShield20!!
    }

@Suppress("ObjectPropertyName")
private var _SearchShield20: ImageVector? = null
