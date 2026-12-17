package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Baserow: ImageVector
    get() {
        if (_Baserow != null) {
            return _Baserow!!
        }
        _Baserow = ImageVector.Builder(
            name = "Baserow",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.291f, 0.068f)
                arcTo(1.29f, 1.29f, 0f, false, false, 0f, 1.36f)
                verticalLineToRelative(3.352f)
                arcToRelative(1.29f, 1.29f, 0f, false, false, 1.291f, 1.291f)
                horizontalLineToRelative(3.354f)
                arcToRelative(1.29f, 1.29f, 0f, false, false, 1.289f, -1.291f)
                verticalLineTo(1.359f)
                arcTo(1.29f, 1.29f, 0f, false, false, 4.644f, 0.07f)
                close()
                moveToRelative(9.033f, 0f)
                arcToRelative(1.29f, 1.29f, 0f, false, false, -1.29f, 1.291f)
                verticalLineToRelative(3.352f)
                arcToRelative(1.29f, 1.29f, 0f, false, false, 1.29f, 1.291f)
                horizontalLineTo(22.71f)
                arcTo(1.29f, 1.29f, 0f, false, false, 24f, 4.711f)
                verticalLineTo(1.359f)
                arcTo(1.29f, 1.29f, 0f, false, false, 22.709f, 0.07f)
                close()
                moveTo(1.291f, 9.033f)
                arcTo(1.29f, 1.29f, 0f, false, false, 0f, 10.323f)
                verticalLineToRelative(3.353f)
                arcToRelative(1.29f, 1.29f, 0f, false, false, 1.291f, 1.29f)
                horizontalLineToRelative(21.418f)
                arcTo(1.29f, 1.29f, 0f, false, false, 24f, 13.677f)
                verticalLineToRelative(-3.354f)
                arcToRelative(1.29f, 1.29f, 0f, false, false, -1.291f, -1.289f)
                close()
                moveToRelative(0f, 8.965f)
                arcTo(1.29f, 1.29f, 0f, false, false, 0f, 19.289f)
                verticalLineToRelative(3.352f)
                arcToRelative(1.29f, 1.29f, 0f, false, false, 1.291f, 1.29f)
                horizontalLineToRelative(12.385f)
                arcToRelative(1.29f, 1.29f, 0f, false, false, 1.29f, -1.29f)
                verticalLineToRelative(-3.352f)
                arcToRelative(1.29f, 1.29f, 0f, false, false, -1.29f, -1.291f)
                close()
                moveToRelative(18.064f, 0f)
                arcToRelative(1.29f, 1.29f, 0f, false, false, -1.289f, 1.291f)
                verticalLineToRelative(3.352f)
                arcToRelative(1.29f, 1.29f, 0f, false, false, 1.29f, 1.29f)
                horizontalLineToRelative(3.353f)
                arcTo(1.29f, 1.29f, 0f, false, false, 24f, 22.642f)
                verticalLineToRelative(-3.352f)
                arcToRelative(1.29f, 1.29f, 0f, false, false, -1.291f, -1.291f)
                close()
            }
        }.build()
        return _Baserow!!
    }

@Suppress("ObjectPropertyName")
private var _Baserow: ImageVector? = null
