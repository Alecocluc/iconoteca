package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Bot28: ImageVector
    get() {
        if (_Bot28 != null) {
            return _Bot28!!
        }
        _Bot28 = ImageVector.Builder(
            name = "Bot28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 1.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(3f)
                horizontalLineToRelative(4.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22f, 5.75f)
                verticalLineToRelative(5.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 19.25f, 14f)
                horizontalLineTo(8.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 6f, 11.25f)
                verticalLineToRelative(-5.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 8.75f, 3f)
                horizontalLineToRelative(4.5f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(6.75f, 16f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4f, 18.75f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 1.98f, 0.96f, 3.64f, 2.72f, 4.78f)
                curveTo(8.44f, 25.4f, 10.92f, 26f, 14f, 26f)
                reflectiveCurveToRelative(5.56f, -0.6f, 7.28f, -1.72f)
                arcTo(5.55f, 5.55f, 0f, false, false, 24f, 19.5f)
                verticalLineToRelative(-0.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 21.25f, 16f)
                horizontalLineTo(6.75f)
                close()
                moveTo(11f, 10f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(7.5f, -1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                close()
            }
        }.build()
        return _Bot28!!
    }

@Suppress("ObjectPropertyName")
private var _Bot28: ImageVector? = null
