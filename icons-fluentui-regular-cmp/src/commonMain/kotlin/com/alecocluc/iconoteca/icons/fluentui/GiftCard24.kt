package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GiftCard24: ImageVector
    get() {
        if (_GiftCard24 != null) {
            return _GiftCard24!!
        }
        _GiftCard24 = ImageVector.Builder(
            name = "GiftCard24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 4f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.25f)
                verticalLineToRelative(8.5f)
                curveTo(2f, 17.55f, 3.46f, 19f, 5.25f, 19f)
                horizontalLineToRelative(13.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-8.5f)
                curveTo(22f, 5.45f, 20.54f, 4f, 18.75f, 4f)
                horizontalLineTo(5.25f)
                close()
                moveTo(3.5f, 7.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineTo(8f)
                verticalLineToRelative(1.2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 9f)
                curveToRelative(0f, 0.36f, 0.07f, 0.7f, 0.2f, 1f)
                horizontalLineTo(3.5f)
                verticalLineTo(7.25f)
                close()
                moveTo(9.5f, 9f)
                arcToRelative(1f, 1f, 0f, true, true, 1f, 1f)
                horizontalLineToRelative(-1f)
                verticalLineTo(9f)
                close()
                moveTo(8f, 10f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, true, true, 1f, -1f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(0f, 2.56f)
                verticalLineToRelative(4.94f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(11.5f)
                horizontalLineToRelative(3.44f)
                lineToRelative(-1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineTo(8f, 12.56f)
                close()
                moveToRelative(1.5f, 4.94f)
                verticalLineToRelative(-4.94f)
                lineToRelative(1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-1.72f, -1.72f)
                horizontalLineToRelative(9.94f)
                verticalLineToRelative(4.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(9.5f)
                close()
                moveToRelative(0f, -10.8f)
                verticalLineTo(5.5f)
                horizontalLineToRelative(9.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(10f)
                horizontalLineToRelative(-7.7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.3f, -3.5f)
                curveToRelative(-0.36f, 0f, -0.7f, 0.07f, -1f, 0.2f)
                close()
            }
        }.build()
        return _GiftCard24!!
    }

@Suppress("ObjectPropertyName")
private var _GiftCard24: ImageVector? = null
