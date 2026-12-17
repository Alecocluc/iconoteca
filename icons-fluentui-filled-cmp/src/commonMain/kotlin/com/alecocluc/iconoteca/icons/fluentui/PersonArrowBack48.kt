package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonArrowBack48: ImageVector
    get() {
        if (_PersonArrowBack48 != null) {
            return _PersonArrowBack48!!
        }
        _PersonArrowBack48 = ImageVector.Builder(
            name = "PersonArrowBack48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 4f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveTo(10.25f, 28f)
                arcTo(4.25f, 4.25f, 0f, false, false, 6f, 32.25f)
                verticalLineTo(33f)
                curveToRelative(0f, 3.76f, 1.94f, 6.57f, 4.92f, 8.38f)
                curveTo(13.85f, 43.16f, 17.79f, 44f, 22f, 44f)
                curveToRelative(1.17f, 0f, 2.32f, -0.06f, 3.43f, -0.2f)
                arcTo(12.95f, 12.95f, 0f, false, true, 24.04f, 28f)
                horizontalLineTo(10.25f)
                close()
                moveTo(46f, 35f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-14.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                lineToRelative(3f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.4f)
                lineTo(30.42f, 35f)
                horizontalLineTo(36f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineToRelative(-5.59f)
                lineToRelative(1.3f, -1.3f)
                close()
            }
        }.build()
        return _PersonArrowBack48!!
    }

@Suppress("ObjectPropertyName")
private var _PersonArrowBack48: ImageVector? = null
