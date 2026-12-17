package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CollectionsAdd20: ImageVector
    get() {
        if (_CollectionsAdd20 != null) {
            return _CollectionsAdd20!!
        }
        _CollectionsAdd20 = ImageVector.Builder(
            name = "CollectionsAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 9.33f)
                verticalLineToRelative(0.93f)
                arcTo(5.5f, 5.5f, 0f, false, false, 10.26f, 18f)
                horizontalLineTo(9.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7f, 15.66f)
                verticalLineTo(9.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.34f, 7f)
                horizontalLineToRelative(6.16f)
                close()
                moveToRelative(-2.84f, -3.3f)
                lineToRelative(0.05f, 0.15f)
                lineTo(13.3f, 6f)
                horizontalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 2.82f)
                verticalLineTo(14.35f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.3f, -1.69f)
                lineToRelative(-0.06f, -0.17f)
                lineToRelative(-1.55f, -5.8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.6f, -3f)
                lineToRelative(0.16f, -0.05f)
                lineToRelative(5.8f, -1.56f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.96f, 1.46f)
                lineToRelative(0.05f, 0.15f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _CollectionsAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _CollectionsAdd20: ImageVector? = null
