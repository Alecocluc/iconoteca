package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhoneSpanOut28: ImageVector
    get() {
        if (_PhoneSpanOut28 != null) {
            return _PhoneSpanOut28!!
        }
        _PhoneSpanOut28 = ImageVector.Builder(
            name = "PhoneSpanOut28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.75f, 2f)
                arcTo(2.75f, 2.75f, 0f, false, false, 6f, 4.75f)
                verticalLineToRelative(4.88f)
                arcToRelative(2.26f, 2.26f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(4.88f)
                arcToRelative(2.26f, 2.26f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 19.25f, 2f)
                horizontalLineTo(8.75f)
                close()
                moveToRelative(13.03f, 9.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(22.44f, 14f)
                horizontalLineToRelative(-4.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.69f)
                lineToRelative(-1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.06f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(3f, -3f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-3f, -3f)
                close()
                moveToRelative(-1.28f, 8.65f)
                curveToRelative(0.48f, 0.17f, 1.02f, 0.17f, 1.5f, 0f)
                verticalLineToRelative(3.38f)
                arcTo(2.75f, 2.75f, 0f, false, true, 19.25f, 26f)
                horizontalLineTo(8.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 6f, 23.25f)
                verticalLineToRelative(-3.38f)
                curveToRelative(0.48f, 0.17f, 1.02f, 0.17f, 1.5f, 0f)
                verticalLineToRelative(3.38f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-3.38f)
                close()
                moveTo(5.56f, 15.5f)
                horizontalLineToRelative(4.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(5.56f)
                lineToRelative(1.72f, -1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-3f, 3f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(3f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(5.56f, 15.5f)
                close()
            }
        }.build()
        return _PhoneSpanOut28!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneSpanOut28: ImageVector? = null
