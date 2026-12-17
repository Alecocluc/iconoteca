package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Diversity48: ImageVector
    get() {
        if (_Diversity48 != null) {
            return _Diversity48!!
        }
        _Diversity48 = ImageVector.Builder(
            name = "Diversity48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26f, 10.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 30.75f, 6f)
                horizontalLineToRelative(6.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 42f, 10.75f)
                verticalLineToRelative(6.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 37.25f, 22f)
                horizontalLineToRelative(-6.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 26f, 17.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveTo(11.1f, 7.8f)
                curveToRelative(1.21f, -2.4f, 4.6f, -2.4f, 5.8f, 0f)
                lineToRelative(4.75f, 9.43f)
                arcToRelative(3.28f, 3.28f, 0f, false, true, -2.9f, 4.77f)
                horizontalLineTo(9.26f)
                curveToRelative(-2.43f, 0f, -4f, -2.59f, -2.9f, -4.77f)
                lineToRelative(4.75f, -9.43f)
                close()
                moveTo(14f, 26f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(19.15f, -0.73f)
                curveToRelative(0.54f, -0.31f, 1.2f, -0.31f, 1.75f, 0f)
                lineToRelative(6.25f, 3.61f)
                curveToRelative(0.54f, 0.32f, 0.88f, 0.9f, 0.88f, 1.52f)
                verticalLineToRelative(7.22f)
                curveToRelative(0f, 0.63f, -0.34f, 1.2f, -0.88f, 1.52f)
                lineToRelative(-6.25f, 3.6f)
                curveToRelative(-0.55f, 0.32f, -1.21f, 0.32f, -1.75f, 0f)
                lineToRelative(-6.26f, -3.6f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -0.88f, -1.52f)
                verticalLineTo(30.4f)
                curveToRelative(0f, -0.63f, 0.34f, -1.2f, 0.88f, -1.52f)
                lineToRelative(6.26f, -3.6f)
                close()
            }
        }.build()
        return _Diversity48!!
    }

@Suppress("ObjectPropertyName")
private var _Diversity48: ImageVector? = null
