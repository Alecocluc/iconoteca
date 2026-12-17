package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BorderRight20: ImageVector
    get() {
        if (_BorderRight20 != null) {
            return _BorderRight20!!
        }
        _BorderRight20 = ImageVector.Builder(
            name = "BorderRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
                moveTo(17f, 8.73f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -1.96f, -2.81f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.58f, 1.38f)
                lineToRelative(0.07f, 0.03f)
                curveToRelative(0.57f, 0.21f, 0.97f, 0.76f, 0.97f, 1.4f)
                verticalLineToRelative(8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.04f, 1.43f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.58f, 1.38f)
                arcTo(3f, 3f, 0f, false, false, 17f, 14f)
                verticalLineTo(8.73f)
                close()
                moveTo(5.45f, 15.4f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.88f, -0.94f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.38f, 0.58f)
                arcToRelative(3f, 3f, 0f, false, false, 1.77f, 1.77f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.49f, -1.41f)
                close()
                moveTo(4.6f, 5.45f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.94f, -0.88f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.58f, -1.38f)
                arcToRelative(3f, 3f, 0f, false, false, -1.77f, 1.77f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.41f, 0.5f)
                close()
                moveTo(11.25f, 17f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                close()
                moveTo(12f, 3.75f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                close()
            }
        }.build()
        return _BorderRight20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderRight20: ImageVector? = null
