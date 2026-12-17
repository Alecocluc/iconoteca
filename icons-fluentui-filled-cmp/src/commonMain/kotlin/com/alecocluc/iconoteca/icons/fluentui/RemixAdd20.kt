package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RemixAdd20: ImageVector
    get() {
        if (_RemixAdd20 != null) {
            return _RemixAdd20!!
        }
        _RemixAdd20 = ImageVector.Builder(
            name = "RemixAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(10f)
                arcToRelative(6.52f, 6.52f, 0f, false, true, 6.5f, 6.5f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -3.03f, 5.5f)
                horizontalLineToRelative(2.34f)
                arcTo(8f, 8f, 0f, false, false, 10f, 2f)
                horizontalLineTo(2.75f)
                close()
                moveToRelative(5.6f, 15.83f)
                arcTo(8f, 8f, 0f, false, true, 4.19f, 4.5f)
                horizontalLineToRelative(2.34f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 3.47f, 12f)
                horizontalLineToRelative(7.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(10f)
                curveToRelative(-0.57f, 0f, -1.12f, -0.06f, -1.65f, -0.17f)
                close()
                moveTo(10f, 7f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _RemixAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _RemixAdd20: ImageVector? = null
