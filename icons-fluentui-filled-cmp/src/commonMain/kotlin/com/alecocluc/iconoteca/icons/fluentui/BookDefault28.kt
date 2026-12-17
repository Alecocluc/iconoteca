package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookDefault28: ImageVector
    get() {
        if (_BookDefault28 != null) {
            return _BookDefault28!!
        }
        _BookDefault28 = ImageVector.Builder(
            name = "BookDefault28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 5.75f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(12.5f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(6.02f)
                curveToRelative(0.12f, 0.85f, 0.85f, 1.5f, 1.73f, 1.5f)
                horizontalLineToRelative(15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-15f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.25f, -3.25f)
                verticalLineTo(5.75f)
                close()
                moveTo(8f, 7.25f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-1f)
                curveTo(20f, 6.56f, 19.44f, 6f, 18.75f, 6f)
                horizontalLineToRelative(-9.5f)
                curveTo(8.56f, 6f, 8f, 6.56f, 8f, 7.25f)
                close()
            }
        }.build()
        return _BookDefault28!!
    }

@Suppress("ObjectPropertyName")
private var _BookDefault28: ImageVector? = null
