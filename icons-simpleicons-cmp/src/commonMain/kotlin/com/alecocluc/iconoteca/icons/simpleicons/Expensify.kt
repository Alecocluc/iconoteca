package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Expensify: ImageVector
    get() {
        if (_Expensify != null) {
            return _Expensify!!
        }
        _Expensify = ImageVector.Builder(
            name = "Expensify",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.16f, 17.52f)
                horizontalLineToRelative(7.68f)
                verticalLineToRelative(-2.28f)
                horizontalLineToRelative(-4.872f)
                verticalLineToRelative(-2.136f)
                horizontalLineToRelative(4.152f)
                verticalLineToRelative(-2.328f)
                horizontalLineToRelative(-4.152f)
                verticalLineToRelative(-2.04f)
                horizontalLineToRelative(4.872f)
                verticalLineTo(6.48f)
                horizontalLineTo(8.16f)
                verticalLineToRelative(11.04f)
                close()
                moveTo(21.6f, 12f)
                arcToRelative(9.608f, 9.608f, 0f, false, true, -2.16f, 6.072f)
                lineToRelative(1.704f, 1.704f)
                arcTo(11.958f, 11.958f, 0f, false, false, 24f, 12f)
                curveToRelative(0f, -2.928f, -1.056f, -5.616f, -2.784f, -7.68f)
                lineToRelative(-1.704f, 1.704f)
                arcTo(9.61f, 9.61f, 0f, false, true, 21.6f, 12f)
                close()
                moveTo(18.072f, 19.44f)
                arcToRelative(9.608f, 9.608f, 0f, false, true, -12.048f, 0.072f)
                lineTo(4.32f, 21.216f)
                arcTo(11.913f, 11.913f, 0f, false, false, 12f, 24f)
                curveToRelative(2.976f, 0f, 5.688f, -1.08f, 7.776f, -2.856f)
                lineToRelative(-1.704f, -1.704f)
                close()
                moveTo(4.632f, 18.168f)
                arcTo(9.613f, 9.613f, 0f, false, true, 2.4f, 12f)
                curveToRelative(0f, -5.304f, 4.296f, -9.6f, 9.6f, -9.6f)
                curveToRelative(2.352f, 0f, 4.488f, 0.84f, 6.168f, 2.232f)
                lineToRelative(1.704f, -1.704f)
                arcTo(12.02f, 12.02f, 0f, false, false, 12f, 0f)
                curveTo(5.376f, 0f, 0f, 5.376f, 0f, 12f)
                curveToRelative(0f, 3f, 1.104f, 5.76f, 2.928f, 7.872f)
                lineToRelative(1.704f, -1.704f)
                close()
            }
        }.build()
        return _Expensify!!
    }

@Suppress("ObjectPropertyName")
private var _Expensify: ImageVector? = null
