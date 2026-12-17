package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhoneDismiss24: ImageVector
    get() {
        if (_PhoneDismiss24 != null) {
            return _PhoneDismiss24!!
        }
        _PhoneDismiss24 = ImageVector.Builder(
            name = "PhoneDismiss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveTo(13.75f, 2f)
                curveTo(14.99f, 2f, 16f, 3f, 16f, 4.25f)
                verticalLineToRelative(6.92f)
                curveToRelative(-0.53f, 0.13f, -1.03f, 0.32f, -1.5f, 0.56f)
                verticalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(5.48f)
                curveToRelative(0.29f, 0.55f, 0.65f, 1.06f, 1.08f, 1.5f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(4.25f)
                curveTo(4f, 3.01f, 5f, 2f, 6.25f, 2f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(1.34f, 12.97f)
                lineToRelative(-0.07f, 0.05f)
                lineToRelative(-0.05f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.57f)
                lineToRelative(0.05f, 0.07f)
                lineToRelative(1.77f, 1.77f)
                lineToRelative(-1.76f, 1.77f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.57f)
                lineToRelative(0.06f, 0.06f)
                lineToRelative(0.07f, 0.06f)
                curveToRelative(0.17f, 0.12f, 0.4f, 0.12f, 0.56f, 0f)
                lineToRelative(0.07f, -0.06f)
                lineToRelative(1.77f, -1.76f)
                lineToRelative(1.77f, 1.77f)
                lineToRelative(0.07f, 0.05f)
                curveToRelative(0.17f, 0.12f, 0.4f, 0.12f, 0.57f, 0f)
                lineToRelative(0.07f, -0.05f)
                lineToRelative(0.05f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.57f)
                lineToRelative(-0.05f, -0.07f)
                lineToRelative(-1.77f, -1.77f)
                lineToRelative(1.77f, -1.77f)
                lineToRelative(0.06f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.57f)
                lineToRelative(-0.06f, -0.07f)
                lineToRelative(-0.07f, -0.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.57f, 0f)
                lineToRelative(-0.07f, 0.05f)
                lineToRelative(-1.77f, 1.77f)
                lineToRelative(-1.77f, -1.77f)
                lineToRelative(-0.07f, -0.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.05f)
                lineToRelative(-0.07f, 0.05f)
                close()
                moveTo(8.75f, 17.5f)
                horizontalLineTo(11f)
                curveToRelative(0f, 0.52f, 0.06f, 1.02f, 0.17f, 1.5f)
                horizontalLineTo(8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _PhoneDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneDismiss24: ImageVector? = null
